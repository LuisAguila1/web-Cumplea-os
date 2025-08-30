// Mostrar mensaje sorpresa y ocultar el primer botón
function mostrarMensaje() {
  document.getElementById("mensaje").style.display = "block";
  document.getElementById("btn1").style.display = "none";

  // Crear el segundo botón
  const btn2 = document.createElement("button");
  btn2.innerText = "✨ Ver Imagen Especial ✨";
  btn2.onclick = mostrarImagenFinal;
  document.body.appendChild(btn2);
}

// Función para limpiar la pantalla y mostrar solo la imagen final
function mostrarImagenFinal() {
  document.body.innerHTML = ""; // Limpia todo

  const imgFinal = document.createElement("img");
  imgFinal.src = "BellaYBestia.jpg"; // 👈 pon aquí la imagen final que quieras
  imgFinal.style.width = "40%";
  imgFinal.style.display = "block";
  imgFinal.style.margin = "50px auto";

  document.body.appendChild(imgFinal);
  const audio = document.createElement("audio");
  audio.src = "Bella.mp3"; // 👈 reemplaza con tu archivo de música o un link
  audio.autoplay = true;
  audio.loop = true; // para que se repita
  document.body.appendChild(audio);
}


// Crear huellitas que caen
function crearHuella() {
  const huella = document.createElement("div");
  huella.classList.add("huella");
  huella.innerHTML = "🐾";
  huella.style.left = Math.random() * 100 + "vw";
  huella.style.animationDuration = (Math.random() * 3 + 3) + "s"; 
  document.body.appendChild(huella);

  setTimeout(() => {
    huella.remove();
  }, 6000);
}

setInterval(crearHuella, 500);