
import CrudPage from "../components/CrudPage";

export default function Evaluaciones() {
  return (
    <CrudPage
      titulo="Evaluaciones"
      endpoint="/evaluaciones"
      campos={[
        { nombre: "aprendizId", etiqueta: "ID del aprendiz", tipo: "number", requerido: true },
        { nombre: "competenciaId", etiqueta: "ID de la competencia", tipo: "number", requerido: true },
        { nombre: "nota", etiqueta: "Nota", tipo: "number", requerido: true, min: 0, max: 9.99, step: 0.01 },
        { nombre: "fechaEvaluacion", etiqueta: "Fecha de evaluación", tipo: "date", requerido: true },
        { nombre: "observacion", etiqueta: "Observación", tipo: "textarea" },
      ]}
      columnas={[
        { nombre: "aprendizId", etiqueta: "ID aprendiz" },
        { nombre: "competenciaId", etiqueta: "ID competencia" },
        { nombre: "nota", etiqueta: "Nota" },
        { nombre: "fechaEvaluacion", etiqueta: "Fecha" },
        { nombre: "observacion", etiqueta: "Observación" },
      ]}
    />
  );
}
