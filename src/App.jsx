import { useState } from "react";
import "./App.css";

function App() {

  const MAX_INTENTOS = 5 ;

  const [intento, setIntento] = useState("");
  const [mensaje, setMensaje] = useState("");
  const [intentos, setIntentos] = useState(0 );

  const comprobarPalabra = async () => {
    if (intentos >= MAX_INTENTOS) {
      setMensaje("Has agotado los intentos");
      return;
    }

    const respuesta = await fetch("http://localhost:8080/api/juego/comprobar", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({ palabra: intento }),
    });

    const texto = await respuesta.text();

    const nuevosIntentos = intentos + 1;

    setIntentos(nuevosIntentos);

    if (texto.includes("Has acertado")) {
      setMensaje(texto);
    } else if (nuevosIntentos >= MAX_INTENTOS) {
      setMensaje("😨 Has perdido. La palabra era REACT");
    } else {
      setMensaje(texto);
    }
  };

  return (
    <div>
      <h1>Adivina la Palabra</h1>

      <p>Adivina una palabra de 5 letras</p>
      <p>Intentos: {intentos} / {MAX_INTENTOS}</p>

      <input
        type="text"
        value={intento}
        onChange={(e) => setIntento(e.target.value)}
        placeholder="Escribe una palabra"
      />

      <button
          onClick={comprobarPalabra}
          disabled={intentos >= MAX_INTENTOS}
      >
          Comprobar
      </button>

      <h2>{mensaje}</h2>

      <p>Intentos: {intentos}</p>
    </div>
  );
}

export default App;