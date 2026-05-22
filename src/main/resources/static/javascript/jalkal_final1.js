
const BASE_URL = `${BASE_URL_All}:8089/JalKal`;
const GEOSERVER_BASE_URL1 = `${GEOSERVER_URL_All}/JalKal`;
const GEOSERVER_BASE_URL = `${GEOSERVER_URL_All}/Lko_Summary`;
ol.proj.useGeographic();




//---------------------- header section start --------------------------//



function updateDateTime() {
  const now = new Date();

  const date = now.toLocaleDateString("en-GB", {
    day: "2-digit",
    month: "short",
    year: "numeric"
  });

  const time = now.toLocaleTimeString();

  document.getElementById("date").innerText = date;
  document.getElementById("time").innerText = time;
}

setInterval(updateDateTime, 1000);
updateDateTime();




const view = new ol.View({
  projection: "EPSG:4326",
  center: [80.9402, 26.8268],
  zoom: 11
});

// 🌍 OSM
const osmLayer = new ol.layer.Tile({
  visible: false,
  source: new ol.source.OSM()
});

// 🛰️ Satellite (ArcGIS)
const satelliteLayer = new ol.layer.Tile({
  visible: true, // default
  source: new ol.source.XYZ({
    url: "https://services.arcgisonline.com/ArcGIS/rest/services/World_Imagery/MapServer/tile/{z}/{y}/{x}"
  })
});

// 🗺️ CartoDB Light
const cartoLayer = new ol.layer.Tile({
  visible: false,
  source: new ol.source.XYZ({
    url: "https://basemaps.cartocdn.com/light_all/{z}/{x}/{y}.png"
  })
});

// 🧭 Topo (OpenTopoMap)
const topoLayer = new ol.layer.Tile({
  visible: false,
  source: new ol.source.XYZ({
    url: "https://tile.opentopomap.org/{z}/{x}/{y}.png"
  })
});

const map = new ol.Map({
  target: "map",
  layers: [
    satelliteLayer,
    osmLayer,
    cartoLayer,
    topoLayer
  ],
  view: view
});


function switchBaseMap(type) {

  // ❌ turn OFF all
  osmLayer.setVisible(false);
  satelliteLayer.setVisible(false);
  cartoLayer.setVisible(false);
  topoLayer.setVisible(false);

  // ✅ turn ON selected
  if (type === "osm") osmLayer.setVisible(true);
  if (type === "satellite") satelliteLayer.setVisible(true);
  if (type === "carto") cartoLayer.setVisible(true);
  if (type === "topo") topoLayer.setVisible(true);
}

// document.querySelector(".reset-btn").onclick = function(){
//   map.getView().setCenter([80.9402, 26.8268]);
//   map.getView().setZoom(12);
// };


var mouse_position = new ol.control.MousePosition({
  coordinateFormat: ol.coordinate.createStringXY(5),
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



// function switchBaseMap(type){
//   osmLayer.setVisible(false);
//   satelliteLayer.setVisible(false);
//   cartoLayer.setVisible(false);

//   if(type==="osm") osmLayer.setVisible(true);
//   if(type==="satellite") satelliteLayer.setVisible(true);
//   if(type==="carto") cartoLayer.setVisible(true);
// }

document.querySelectorAll('input[name="basemap"]').forEach(el=>{
  el.addEventListener("change", function(){
    switchBaseMap(this.value);
  });
});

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
  }),
});

map.addLayer(ward_boundary);


/* STYLE FUNCTION */
function createStyle(color){
  return new ol.style.Style({
    image: new ol.style.Circle({
      radius: 6,
      fill: new ol.style.Fill({ color }),
      stroke: new ol.style.Stroke({ color:"#fff", width:2 })
    })
  });
}

/* SOURCES */
const cwr = new ol.source.Vector();
const tubewell = new ol.source.Vector();
const oht = new ol.source.Vector();

/* LAYERS */
const cwrLayer = new ol.layer.Vector({ source:cwr, visible:true, style:new ol.style.Style({
    image: new ol.style.Circle({
      radius: 6,
      fill: new ol.style.Fill({
        color: "red"
      }),
      stroke: new ol.style.Stroke({
        color: "white",
        width: 2
      })
    })
  }) });
const tubewellLayer = new ol.layer.Vector({ source:tubewell, visible:false, style:createStyle("blue") });
const ohtLayer = new ol.layer.Vector({ source:oht, visible:false, style:createStyle("#f1c40f") });

map.addLayer(cwrLayer);
map.addLayer(tubewellLayer);
map.addLayer(ohtLayer);







/* FETCH FUNCTION */
/*function loadData(url, source, type){
  fetch(url)
  .then(res => res.json())
  .then(result => {

    // handle both cases (safe)
    const data = result.data || result;

    if (!Array.isArray(data)) {
      console.error("Invalid API response:", result);
      return;
    }

    const features = data.map(item => new ol.Feature({
      geometry: new ol.geom.Point([+item.longitude, +item.latitude]),
      id: item[type+"_id"],
      zone_no: item.zone_no,
      ward_no: item.ward_no,
      ward_name: item.ward_name,
      capacity: item.capacity,
      image_urls: item.image_urls
    }));

    source.addFeatures(features);
  })
  .catch(err => console.error("API Error:", err));
}

/* CALL API */
/*loadData(`${BASE_URL}/getcwr`, cwr, "cwr");
loadData(`${BASE_URL}/gettubewell`, tubewell, "tubewell");
loadData(`${BASE_URL}/getOht`, oht, "oht");

/* TOGGLE */
/*document.getElementById("cwrLayer").onchange = e => cwrLayer.setVisible(e.target.checked);
document.getElementById("tubewellLayer").onchange = e => tubewellLayer.setVisible(e.target.checked);
document.getElementById("ohtLayer").onchange = e => ohtLayer.setVisible(e.target.checked);*/


/* ================= CONFIG ================= */
const CACHE_TIME = 2 * 60 * 1000; // 2 minutes

/* ================= UPDATE LEGEND ================= */
function updateLegend(data){
  document.getElementById("cwrCount").innerText = data.cwr ?? 0;
  document.getElementById("ohtCount").innerText = data.oht ?? 0;
  document.getElementById("tubewellCount").innerText = data.tubewell ?? 0;
}

/* ================= LOAD COUNTS (WITH CACHE) ================= */
function loadCounts() {

  const cached = JSON.parse(localStorage.getItem("jalkal_counts") || "{}");

  // ✅ Use cache if not expired
  if (cached.data && (Date.now() - cached.time < CACHE_TIME)) {
    updateLegend(cached.data);
    return;
  }

  // ✅ Fetch fresh data
  fetch(`${BASE_URL}/counts`)
    .then(res => res.json())
    .then(data => {

      // store cache
      localStorage.setItem("jalkal_counts", JSON.stringify({
        data: data,
        time: Date.now()
      }));

      updateLegend(data);
    })
    .catch(err => console.error("Count API Error:", err));
}

/* ================= LOAD FEATURES ================= */
function loadData(url, source, type){
  fetch(url)
  .then(res => res.json())
  .then(result => {

    const data = result.data || result;

    if (!Array.isArray(data)) {
      console.error("Invalid API response:", result);
      return;
    }

    const features = data.map(item => new ol.Feature({
      geometry: new ol.geom.Point([+item.longitude, +item.latitude]),
      id: item[type+"_id"],
      zone_no: item.zone_no,
      ward_no: item.ward_no,
      ward_name: item.ward_name,
      capacity: item.capacity,
      image_urls: item.image_urls
    }));

    source.addFeatures(features);
  })
  .catch(err => console.error("Layer API Error:", err));
}

/* ================= REFRESH LAYERS ================= */
function refreshLayers(){

  // clear old features
  cwr.clear();
  oht.clear();
  tubewell.clear();

  // reload
  loadData(`${BASE_URL}/getcwr`, cwr, "cwr");
  loadData(`${BASE_URL}/getOht`, oht, "oht");
  loadData(`${BASE_URL}/gettubewell`, tubewell, "tubewell");
}

/* ================= FULL REFRESH ================= */
function fullRefresh(){
  loadCounts();
  refreshLayers();
}

/* ================= INITIAL LOAD ================= */
fullRefresh();

/* ================= AUTO REFRESH ================= */
// every 2 minutes
setInterval(fullRefresh, 120000);







document.addEventListener("DOMContentLoaded", function () {

  const cwrCheckbox = document.getElementById("cwrLayer");
  const tubewellCheckbox = document.getElementById("tubewellLayer");
  const ohtCheckbox = document.getElementById("ohtLayer");

  // safety check
  if (!cwrCheckbox || !tubewellCheckbox || !ohtCheckbox) {
    console.error("Layer toggle elements not found");
    return;
  }

  // CWR toggle
  cwrCheckbox.addEventListener("change", function (e) {
    cwrLayer.setVisible(e.target.checked);
  });

  // Tubewell toggle
  tubewellCheckbox.addEventListener("change", function (e) {
    tubewellLayer.setVisible(e.target.checked);
  });

  // OHT toggle
  ohtCheckbox.addEventListener("change", function (e) {
    ohtLayer.setVisible(e.target.checked);
  });

});

//------------------cashimg for large images--------------------------//
const cache = {
  cwr: { data: [], images: {} },
  oht: { data: [], images: {} },
  tubewell: { data: [], images: {} }
};

async function loadAllData() {
  try {
    const [cwrRes, ohtRes, twRes] = await Promise.all([
      fetch(`${BASE_URL}/getcwr`),
      fetch(`${BASE_URL}/getOht`),
      fetch(`${BASE_URL}/gettubewell`)
    ]);

    const [cwr, oht, tw] = await Promise.all([
      cwrRes.json(),
      ohtRes.json(),
      twRes.json()
    ]);

    cache.cwr.data = cwr.data || [];
    cache.oht.data = oht.data || [];
    cache.tubewell.data = tw.data || [];

    console.log("ALL DATA LOADED");
  } catch (e) {
    console.error("Load error:", e);
  }
}

loadAllData();

async function getBase64(type, id) {

  if (cache[type].images[id]) {
    return cache[type].images[id];
  }

  try {
    const res = await fetch(`${BASE_URL}/get${type}-base64/${id}`);
    const data = await res.json();

    let html = "";

    if (data.images?.length) {

      html = data.images.map(img => {

        // 🔴 convert base64 → blob URL
        const byteString = atob(img.split(',')[1]);
        const mimeString = img.split(',')[0].split(':')[1].split(';')[0];

        const ab = new ArrayBuffer(byteString.length);
        const ia = new Uint8Array(ab);

        for (let i = 0; i < byteString.length; i++) {
          ia[i] = byteString.charCodeAt(i);
        }

        const blob = new Blob([ab], { type: mimeString });
        const url = URL.createObjectURL(blob);

        return `
          <a href="${url}" target="_blank">
            <img src="${img}" width="70"
              style="margin:5px;border-radius:6px;cursor:pointer"/>
          </a>
        `;
      }).join("");
    }

    cache[type].images[id] = html;
    return html;

  } catch (e) {
    console.error("Base64 error:", e);
    return "";
  }
}

//--------------------compress the base64 images code-----------------------//

async function compressBase64Image(base64, maxWidth = 400, quality = 0.6) {
  return new Promise(resolve => {

    const img = new Image();

    img.onload = () => {
      const canvas = document.createElement("canvas");
      const ctx = canvas.getContext("2d");

      const ratio = img.width / img.height;

      canvas.width = maxWidth;
      canvas.height = maxWidth / ratio;

      ctx.drawImage(img, 0, 0, canvas.width, canvas.height);

      resolve(canvas.toDataURL("image/jpeg", quality));
    };

    // 🔴 ADD THIS
    img.onerror = () => {
      console.error("Image load failed, using original");
      resolve(base64); // fallback
    };

    img.src = base64;
  });
}

map.on("singleclick", function(evt){

  map.forEachFeatureAtPixel(evt.pixel, function(feature){

    (async () => {

      const props = feature.getProperties();
      const id = props.id;

      // 🔴 IMPORTANT: set type manually per layer
      let type = "cwr"; 
      // if needed:
      // if (props.layer === "oht") type = "oht";

      contents.innerHTML = `
        <b>ID:</b> ${id} <br/>
        <b>Zone:</b> ${props.zone_no} <br/>
        <b>Ward:</b> ${props.ward_no} <br/>
        <b>Ward Name:</b> ${props.ward_name} <br/>
        <b>Capacity:</b> ${props.capacity} <br/><br/>
        <b>Images:</b><br/>
        <div id="imgContainer">Loading...</div>
      `;

      overlay.setPosition(evt.coordinate);

      let finalHTML = "";

      // =========================
      // 🔹 PATH IMAGES (from cache)
      // =========================
      const asset = getAsset(type, id);

      if (asset?.image_urls?.length) {
        finalHTML += asset.image_urls.map(img => `
          <img src="${img}" width="70"
            style="margin:5px;border-radius:6px"
            onerror="this.style.display='none'" />
        `).join("");
      }

      // =========================
      // 🔹 BASE64 IMAGES (cached)
      // =========================
      const base64HTML = await getBase64(type, id);
      finalHTML += base64HTML;

      // =========================
      // 🔹 FINAL RENDER
      // =========================
      document.getElementById("imgContainer").innerHTML =
        finalHTML || "No Image";

    })();

  });

});

/*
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

});*/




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
