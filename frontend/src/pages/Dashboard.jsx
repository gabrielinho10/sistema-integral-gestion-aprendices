
import { useEffect, useState } from "react";
import { Alert, Avatar, Box, Card, CardContent, CircularProgress, Typography } from "@mui/material";
import api from "../api/api";

import GroupsIcon from "@mui/icons-material/Groups";
import SchoolIcon from "@mui/icons-material/School";
import MenuBookIcon from "@mui/icons-material/MenuBook";
import AssignmentIcon from "@mui/icons-material/Assignment";
import AssessmentIcon from "@mui/icons-material/Assessment";
import PeopleIcon from "@mui/icons-material/People";

export default function Dashboard() {
  const [resumen, setResumen] = useState(null);
  const [error, setError] = useState("");

  useEffect(() => {
    api.get("/dashboard/resumen")
      .then((respuesta) => setResumen(respuesta.data))
      .catch((err) => {
        console.error(err);
        setError("No fue posible consultar las estadísticas.");
      });
  }, []);

  const tarjetas = resumen ? [
    { titulo: "Total aprendices", valor: resumen.totalAprendices, icono: <GroupsIcon />, color: "#1976D2" },
    { titulo: "Aprendices activos", valor: resumen.aprendicesActivos, icono: <PeopleIcon />, color: "#2E7D32" },
    { titulo: "Instructores", valor: resumen.totalInstructores, icono: <SchoolIcon />, color: "#8E24AA" },
    { titulo: "Total fichas", valor: resumen.totalFichas, icono: <MenuBookIcon />, color: "#ED6C02" },
    { titulo: "Fichas activas", valor: resumen.fichasActivas, icono: <AssignmentIcon />, color: "#0288D1" },
    { titulo: "Competencias", valor: resumen.totalCompetencias, icono: <MenuBookIcon />, color: "#00897B" },
    { titulo: "Evaluaciones", valor: resumen.totalEvaluaciones, icono: <AssessmentIcon />, color: "#D32F2F" },
    { titulo: "Promedio general", valor: Number(resumen.promedioGeneral).toFixed(2), icono: <AssessmentIcon />, color: "#5E35B1" },
  ] : [];

  if (!resumen && !error) {
    return <Box sx={{ display: "flex", justifyContent: "center", p: 5 }}><CircularProgress /></Box>;
  }

  return (
    <Box>
      <Typography variant="h4" fontWeight="bold" color="primary">
        Dashboard
      </Typography>
      <Typography color="text.secondary" sx={{ mt: 1, mb: 4 }}>
        Resumen general del Sistema Integral de Gestión de Aprendices
      </Typography>

      {error && <Alert severity="error">{error}</Alert>}

      <Box sx={{
        display: "grid",
        gridTemplateColumns: { xs: "1fr", sm: "repeat(2, 1fr)", lg: "repeat(4, 1fr)" },
        gap: 2.5,
      }}>
        {tarjetas.map((tarjeta) => (
          <Card key={tarjeta.titulo} sx={{ borderRadius: 3 }}>
            <CardContent sx={{ display: "flex", alignItems: "center", gap: 2 }}>
              <Avatar sx={{ bgcolor: `${tarjeta.color}18`, color: tarjeta.color, width: 52, height: 52 }}>
                {tarjeta.icono}
              </Avatar>
              <Box>
                <Typography variant="body2" color="text.secondary">{tarjeta.titulo}</Typography>
                <Typography variant="h4" fontWeight="bold" color="primary">{tarjeta.valor}</Typography>
              </Box>
            </CardContent>
          </Card>
        ))}
      </Box>

      <Card sx={{ mt: 4, borderRadius: 3 }}>
        <CardContent sx={{ p: 3 }}>
          <Typography variant="h6" fontWeight="bold" color="primary">
            Bienvenido al sistema
          </Typography>
          <Typography color="text.secondary" sx={{ mt: 1 }}>
            Desde este panel podrás administrar aprendices, instructores,
            fichas, competencias y evaluaciones.
          </Typography>
        </CardContent>
      </Card>
    </Box>
  );
}
