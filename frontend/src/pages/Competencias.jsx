
import CrudPage from "../components/CrudPage";

export default function Competencias() {
  return (
    <CrudPage
      titulo="Competencias"
      endpoint="/competencias"
      campos={[
        { nombre: "codigo", etiqueta: "Código", requerido: true },
        { nombre: "nombre", etiqueta: "Nombre de la competencia", requerido: true },
        { nombre: "descripcion", etiqueta: "Descripción", tipo: "textarea" },
        {
          nombre: "estado",
          etiqueta: "Estado",
          tipo: "select",
          valorInicial: true,
          opciones: [
            { valor: true, etiqueta: "Activa" },
            { valor: false, etiqueta: "Inactiva" },
          ],
        },
      ]}
      columnas={[
        { nombre: "codigo", etiqueta: "Código" },
        { nombre: "nombre", etiqueta: "Competencia" },
        { nombre: "descripcion", etiqueta: "Descripción" },
        {
          nombre: "estado",
          etiqueta: "Estado",
          formatear: (valor) => valor ? "Activa" : "Inactiva",
        },
      ]}
    />
  );
}
