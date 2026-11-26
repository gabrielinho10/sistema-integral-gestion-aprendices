
import CrudPage from "../components/CrudPage";

export default function Fichas() {
  return (
    <CrudPage
      titulo="Fichas"
      endpoint="/fichas"
      campos={[
        { nombre: "numeroFicha", etiqueta: "Número de ficha", requerido: true },
        { nombre: "nombrePrograma", etiqueta: "Nombre del programa", requerido: true },
        { nombre: "fechaInicio", etiqueta: "Fecha de inicio", tipo: "date" },
        { nombre: "fechaFin", etiqueta: "Fecha de finalización", tipo: "date" },
        {
          nombre: "estado",
          etiqueta: "Estado",
          tipo: "select",
          valorInicial: "ACTIVA",
          opciones: [
            { valor: "ACTIVA", etiqueta: "Activa" },
            { valor: "INACTIVA", etiqueta: "Inactiva" },
            { valor: "FINALIZADA", etiqueta: "Finalizada" },
          ],
        },
        { nombre: "instructorId", etiqueta: "ID del instructor", tipo: "number" },
      ]}
      columnas={[
        { nombre: "numeroFicha", etiqueta: "Número de ficha" },
        { nombre: "nombrePrograma", etiqueta: "Programa" },
        { nombre: "fechaInicio", etiqueta: "Fecha de inicio" },
        { nombre: "fechaFin", etiqueta: "Fecha de finalización" },
        { nombre: "estado", etiqueta: "Estado" },
        { nombre: "instructorId", etiqueta: "ID instructor" },
      ]}
    />
  );
}
