
const BASE_URL = `${BASE_URL_All}:8089/JalKal`;
const GEOSERVER_BASE_URL1 = `${GEOSERVER_URL_All}/JalKal`;
const GEOSERVER_BASE_URL = `${GEOSERVER_URL_All}/Lko_Summary`;
ol.proj.useGeographic();




//---------------------- header section start --------------------------//

// Grouped event listeners for similar functionality
function hideElements(elementIds) {
  elementIds.forEach(id => {
    const element = document.getElementById(id);
    if (element) { element.style.display = 'none' }
  });
}

function showElements(elementIds) {
  elementIds.forEach(id => {
    const element = document.getElementById(id);
    if (element) { element.style.display = 'block'; }
  });
}


//------------------------------------ summary tables show and hide elements -------------------------


var map, geojson, featureOverlay, overlays, style;
var selected, features, layer_name, layerControl;
var content, draw;
var selectedFeature;
// const london = fromLonLat([-0.12755, 51.507222]);

var view = new ol.View({
  projection: "EPSG:4326",
  center: [80.9402, 26.8268],
  zoom: 12,
});

var base_maps = new ol.layer.Group({
  title: "Base maps",
  layers: [
    new ol.layer.Tile({
      title: "OSM",
      type: "base",
      visible: false,
      source: new ol.source.OSM(),

    }),
    new ol.layer.Tile({
      title: "CartoDB Positron",
      type: "base",
      visible: false,
      source: new ol.source.XYZ({
        url: "https://{1-4}.basemaps.cartocdn.com/light_all/{z}/{x}/{y}.png",
        attributions:
          '&copy; <a href="https://www.openstreetmap.org/copyright">OpenStreetMap</a> contributors &copy; <a href="https://carto.com/attributions">CARTO</a>',
        crossOrigin: "anonymous"
      }),
    }),
    new ol.layer.Tile({
      source: new ol.source.TileJSON({
        attributions: "@MapTiler",
        url: "https://api.maptiler.com/maps/toner-v2/tiles.json?key=iVy8qXSX5hN7aJhQp2Na",
        crossOrigin: "anonymous"
      }),
      title: "Toner",
      type: "base",
      visible: false,
    }),

    new ol.layer.Tile({
      source: new ol.source.TileJSON({
        attributions: "@MapTiler",
        url: "https://api.maptiler.com/maps/topo-v2/tiles.json?key=iVy8qXSX5hN7aJhQp2Na",
        crossOrigin: "anonymous"
      }),
      title: "Topo",
      type: "base",
      visible: false,
      maxZoom: 23,
    }),

    new ol.layer.Tile({
      source: new ol.source.TileJSON({
        attributions: "@MapTiler",
        url: "https://api.maptiler.com/maps/backdrop/tiles.json?key=iVy8qXSX5hN7aJhQp2Na",
        crossOrigin: "anonymous"
      }),
      title: "Backdrop",
      type: "base",
      visible: false,
    }),

    new ol.layer.Tile({
      source: new ol.source.TileJSON({
        attributions: "@MapTiler",
        url: "https://api.maptiler.com/maps/outdoor-v2/tiles.json?key=iVy8qXSX5hN7aJhQp2Na",
        crossOrigin: "anonymous",
      }),
      title: "Outdoor",
      type: "base",
      visible: false,
    }),
    new ol.layer.Tile({
      title: "Satellite",
      type: "base",
      visible: true,
      source: new ol.source.XYZ({
        //  attributions: ['Powered by Esri',
        //      'Source: Esri, DigitalGlobe, GeoEye, Earthstar Geographics, CNES/Airbus DS, USDA, USGS, AeroGRID, IGN, and the GIS User Community'
        //  ],
        attributionsCollapsible: false,
        url: "https://services.arcgisonline.com/ArcGIS/rest/services/World_Imagery/MapServer/tile/{z}/{y}/{x}",
        crossOrigin: "anonymous",
        maxZoom: 23,
      }),
    }),
  ],
});


function zoomToIndia() {
    const view = map.getView();

    // Define the approximate bounding box for India
    const extent = ol.proj.transformExtent(
        [82.44302446765529, 26.71400889838419, 82.54602173765878, 26.811349630444568], 
        'EPSG:4326', 
        view.getProjection() 
    );
    // Set the map's center and zoom level explicitly
    view.setCenter([80.9402, 26.8268]);
    view.setZoom(12); 
    view.setRotation(0);

}



var overlays = new ol.layer.Group({
  title: "Overlays",
  layers: [],
});

map = new ol.Map({
  target: "map",
  view: view,
  // overlays: [overlay]
});
window.olMap = map;
map.addLayer(base_maps);
map.addLayer(overlays);

var OSM = new ol.layer.Tile({
  source: new ol.source.OSM(),
  type: "base",
  title: "OSM",
});

layerSwitcher = new ol.control.LayerSwitcher({
  activationMode: "click",
  startActive: false,
  tipLabel: "Layers", // Optional label for button
  groupSelectStyle: "children", // Can be 'children' [default], 'group' or 'none'
  collapseTipLabel: "Collapse layers",
});

map.addControl(layerSwitcher);

layerSwitcher.renderPanel();
var mouse_position = new ol.control.MousePosition({
  coordinateFormat: ol.coordinate.createStringXY(4),
  projection: 'EPSG:4326'
});

map.addControl(mouse_position);
var scale_line = new ol.control.ScaleLine({
  units: 'metric',
  bar: true,
  steps: 6,
  text: true,
  minWidth: 140,
  target: 'scale_bar'
});

map.addControl(scale_line);

//---------------------Humburger menu code (can be enabled if sidebar functionality is needed in the future)------------------//

// const hamburger = document.querySelector(".hamburger");
// const sidebar = document.querySelector(".sidebar");
// const cancelIcon = document.querySelector(".cancel-icon");

// hamburger.addEventListener("click", () => {
//   sidebar.classList.toggle("show");

// });

// cancelIcon.addEventListener("click", () => {
//   sidebar.classList.remove("show");
// });
let selectedRoadId = null;

//-----------------------------------Boundaries------------------------------------//
var zone_boundary = new ol.layer.Image({
  title: "Lucknow Zone Boundary",
  //  extent: [-180, -90, -180, 90],
  source: new ol.source.ImageWMS({
    url: `${GEOSERVER_BASE_URL}/wms?`,
    crossOrigin: "anonymous", //  REQUIRED
    params: {
      LAYERS: "Lko_Summary:lucknow_zone_boundary",
    },
    ratio: 1,
    serverType: "geoserver",
	crossOrigin: "anonymous",
  }),
 
});
//overlays.getLayers().push(LNN_Boundary);
map.addLayer(zone_boundary);

var ward_boundary = new ol.layer.Image({
  title: "Lucknow Ward Boundary",
  //  extent: [-180, -90, -180, 90],
  source: new ol.source.ImageWMS({
    url: `${GEOSERVER_BASE_URL}/wms?`,
    crossOrigin: "anonymous", //  REQUIRED
    params: {
      LAYERS: "Lko_Summary:lucknow_ward_boundary",
    },
    ratio: 1,
    serverType: "geoserver",
	crossOrigin: "anonymous",
  }),
  
});

map.addLayer(ward_boundary);

/*
const cwr = new ol.layer.Vector({
  source: new ol.source.Vector({
    url: "http://103.15.81.74:8080/geoserver/JalKal/ows?service=WFS&version=1.0.0&request=GetFeature&typeName=JalKal:lucknow_cwr_jalkal_updated&outputFormat=application/json",
    format: new ol.format.GeoJSON()
  }),
 visible: false,
  style: new ol.style.Style({
    image: new ol.style.Circle({
      radius: 6,
      fill: new ol.style.Fill({
        color: "yellow"
      }),
      stroke: new ol.style.Stroke({
        color: "white",
        width: 3
      })
    })
  })
});
map.addLayer(cwr);


const tubewell = new ol.layer.Vector({
  source: new ol.source.Vector({
    url: "http://103.15.81.74:8080/geoserver/JalKal/ows?service=WFS&version=1.0.0&request=GetFeature&typeName=JalKal:lucknow_tubewell_jalkal_updated&outputFormat=application/json",
    format: new ol.format.GeoJSON()
  }),
 visible: false,
  style: new ol.style.Style({
    image: new ol.style.Circle({
      radius: 6,
      fill: new ol.style.Fill({
        color: "blue"
      }),
      stroke: new ol.style.Stroke({
        color: "white",
        width: 3
      })
    })
  })
});
map.addLayer(tubewell);


const oht = new ol.layer.Vector({
  source: new ol.source.Vector({
    url: "	http://103.15.81.74:8080/geoserver/Jalkal/ows?service=WFS&version=1.0.0&request=GetFeature&typeName=Jalkal:lucknow_oht_jalkal_updated&outputFormat=application/json&maxFeatures=100",
    format: new ol.format.GeoJSON()
  }),
 visible: false,
  style: new ol.style.Style({
    image: new ol.style.Circle({
      radius: 6,
      fill: new ol.style.Fill({
        color: "red"
      }),
      stroke: new ol.style.Stroke({
        color: "white",
        width: 4
      })
    })
  })
});
map.addLayer(oht);

document.getElementById("cwrLayer").addEventListener("change", function() {
  cwr.setVisible(this.checked);
});

document.getElementById("tubewellLayer").addEventListener("change", function() {
  tubewell.setVisible(this.checked);
});

document.getElementById("ohtLayer").addEventListener("change", function() {
  oht.setVisible(this.checked);
});
*/



const ohtSource = new ol.source.Vector();

const ohtLayer = new ol.layer.Vector({
  source: ohtSource,
  visible: false,
  style: new ol.style.Style({
    image: new ol.style.Circle({
      radius: 6,
      fill: new ol.style.Fill({
        color: "yellow"
      }),
      stroke: new ol.style.Stroke({
        color: "white",
        width: 2
      })
    })
  })
});

map.addLayer(ohtLayer);

// 🔴 FETCH API
fetch(`${BASE_URL}/getOht`)
.then(res => res.json())
.then(result => {

    const features = [];

    result.data.forEach(item => {

        const feature = new ol.Feature({
            geometry: new ol.geom.Point([
                parseFloat(item.longitude),
                parseFloat(item.latitude)
            ]),
            id : item.oht_id,
            zone_no: item.zone_no,
            ward_no: item.ward_no,
            ward_name: item.ward_name,
            capacity: item.capacity,
            image_urls: item.image_urls   // ✅ IMPORTANT
        });

        features.push(feature);
    });

    ohtSource.addFeatures(features);
});



// ✅ TOGGLE OHT
document.getElementById("ohtLayer").addEventListener("change", function () {
  ohtLayer.setVisible(this.checked);
});


const cwr = new ol.source.Vector();

const cwrLayer = new ol.layer.Vector({
  source: cwr,
  visible: true,
  style: new ol.style.Style({
    image: new ol.style.Circle({
      radius: 6,
      fill: new ol.style.Fill({ color: "red" }),
      stroke: new ol.style.Stroke({ color: "white", width: 2 })
    })
  })
});

map.addLayer(cwrLayer);

// 🔴 FETCH API
fetch(`${BASE_URL}/getcwr`)
.then(res => res.json())
.then(result => {

    const features = [];

    result.data.forEach(item => {

        const feature = new ol.Feature({
            geometry: new ol.geom.Point([
                parseFloat(item.longitude),
                parseFloat(item.latitude)
            ]),
            id : item.cwr_id,
            zone_no: item.zone_no,
            ward_no: item.ward_no,
            ward_name: item.ward_name,
            capacity: item.capacity,
            image_urls: item.image_urls   // ✅ IMPORTANT
        });

        features.push(feature);
    });

    cwr.addFeatures(features);
});



// ✅ TOGGLE CWR
document.getElementById("cwrLayer").addEventListener("change", function () {
  cwrLayer.setVisible(this.checked);
});

//------------------tubewell section start-----------//

const tubewell = new ol.source.Vector();

const tubewellLayer = new ol.layer.Vector({
  source: tubewell,
  visible: false,
  style: new ol.style.Style({
    image: new ol.style.Circle({
      radius: 6,
      fill: new ol.style.Fill({
        color: "blue"
      }),
      stroke: new ol.style.Stroke({
        color: "white",
        width: 2
      })
    })
  })
});

map.addLayer(tubewellLayer);

fetch(`${BASE_URL}/gettubewell`)
.then(res => res.json())
.then(result => {

    const features = [];

    result.data.forEach(item => {

        const feature = new ol.Feature({
            geometry: new ol.geom.Point([
                parseFloat(item.longitude),
                parseFloat(item.latitude)
            ]),
            id : item.tubewell_id,
            zone_no: item.zone_no,
            ward_no: item.ward_no,
            ward_name: item.ward_name,
          //  capacity: item.capacity,
            image_urls: item.image_urls   // ✅ IMPORTANT
        });

        features.push(feature);
    });

    tubewell.addFeatures(features);
});


// ✅ TOGGLE TUBEWELL
document.getElementById("tubewellLayer").addEventListener("change", function () {
  tubewellLayer.setVisible(this.checked);
});






map.on("singleclick", function(evt){

  map.forEachFeatureAtPixel(evt.pixel, function(feature){

      const props = feature.getProperties();

     const imagesHTML = props.image_urls?.length
  ? props.image_urls.map(img =>
      `<img src="${img}" width="60" style="margin:5px;cursor:pointer"
        onclick="window.open('${img}', '_blank')"/>`
    ).join("")
  : "No Image";

contents.innerHTML = `
 <b>ID:</b> ${props.id} <br/>
  <b>Zone:</b> ${props.zone_no} <br/>
  <b>Ward:</b> ${props.ward_no} <br/>
  <b>Ward Name:</b> ${props.ward_name} <br/>
  <b>Capacity:</b> ${props.capacity} <br/><br/>

  <b>Images:</b><br/>
  ${imagesHTML}
`;
      overlay.setPosition(evt.coordinate);
  });

});

//--------popup code-----------------//

const container = document.getElementById("popup");
const contents = document.getElementById("popup-content");
const closer = document.getElementById("popup-closer");

const overlay = new ol.Overlay({
  element: container,
  autoPan: true,
  autoPanAnimation: {
    duration: 250
  }
});

map.addOverlay(overlay);

closer.onclick = function () {
  overlay.setPosition(undefined);
  closer.blur();
  return false;
};






/*
map.on("singleclick", function(evt){

  map.forEachFeatureAtPixel(evt.pixel, function(feature){

      const props = feature.getProperties();

      contents.innerHTML = `
        <b>Name:</b> ${props.name}<br>
        <b>Zone:</b> ${props.zone}<br>
        <b>Ward No.:</b> ${props.ward_no}<br>
        <b>Ward Name:</b> ${props.ward_name}<br>
        <b>Capacity:</b> ${props.capacity}<br>
      `;

      overlay.setPosition(evt.coordinate);

  });

});*/








/*
const container = document.getElementById("popup");
const contents = document.getElementById("popup-content");
const closer = document.getElementById("popup-closer");

const overlay = new ol.Overlay({
  element: container,
  autoPan: true,
  autoPanAnimation: {
    duration: 250
  }
});

map.addOverlay(overlay);

closer.onclick = function () {
  overlay.setPosition(undefined);
  closer.blur();
  return false;
};

map.on("singleclick", function (evt) {

  map.forEachFeatureAtPixel(evt.pixel, function (feature) {

    const props = feature.getProperties();

    const imageBase64 = props.img1;

    const html = `
      <b>Name:</b> ${props.name || "NA"} <br>
      <b>Zone:</b> ${props.zone_no || "NA"} <br>
      <b>Ward No.:</b> ${props.ward_no || "NA"} <br><br>
       <b>Ward Name:</b> ${props.ward_name || "NA"} <br><br>
        <b>Mohalla Name:</b> ${props.mohalla_name || "NA"} <br><br>
       <b>Capacity:</b> ${props.capacity || "NA"} <br><br>
 <b>Constructed By:</b> ${props.constructed_by || "NA"} <br><br>
  <b>Constructed Year:</b> ${props.constructed_year || "NA"} <br><br>
      <img src="data:image/jpeg;base64,${imageBase64}" 
           style="width:200px;height:auto;border-radius:4px;">
    `;

    contents.innerHTML = html;
    overlay.setPosition(evt.coordinate);

  });

});*/

