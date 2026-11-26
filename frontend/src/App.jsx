
import {
  BrowserRouter,
  Routes,
  Route,
  NavLink,
  useLocation,
} from "react-router-dom";

import {
  AppBar,
  Avatar,
  Box,
  CssBaseline,
  Divider,
  Drawer,
  List,
  ListItemButton,
  ListItemIcon,
  ListItemText,
  Toolbar,
  Typography,
  ThemeProvider,
  createTheme,
} from "@mui/material";

import DashboardIcon from "@mui/icons-material/Dashboard";
import GroupsIcon from "@mui/icons-material/Groups";
import SchoolIcon from "@mui/icons-material/School";
import MenuBookIcon from "@mui/icons-material/MenuBook";
import AssignmentIcon from "@mui/icons-material/Assignment";
import AssessmentIcon from "@mui/icons-material/Assessment";
import PeopleIcon from "@mui/icons-material/People";

import Dashboard from "./pages/Dashboard";
import Aprendices from "./pages/Aprendices";
import Instructores from "./pages/Instructores";
import Fichas from "./pages/Fichas";
import Competencias from "./pages/Competencias";
import Evaluaciones from "./pages/Evaluaciones";
import Usuarios from "./pages/Usuarios";

const anchoMenu = 260;

const tema = createTheme({
  palette: {
    primary: { main: "#12345A" },
    background: { default: "#F3F6FB" },
  },
  typography: {
    fontFamily: "Arial, sans-serif",
  },
});

const opciones = [
  { nombre: "Dashboard", ruta: "/", icono: <DashboardIcon /> },
  { nombre: "Aprendices", ruta: "/aprendices", icono: <GroupsIcon /> },
  { nombre: "Instructores", ruta: "/instructores", icono: <SchoolIcon /> },
  { nombre: "Fichas", ruta: "/fichas", icono: <MenuBookIcon /> },
  { nombre: "Competencias", ruta: "/competencias", icono: <AssignmentIcon /> },
  { nombre: "Evaluaciones", ruta: "/evaluaciones", icono: <AssessmentIcon /> },
  { nombre: "Usuarios", ruta: "/usuarios", icono: <PeopleIcon /> },
];

function EstructuraSistema() {
  const ubicacion = useLocation();

  const moduloActual =
    opciones.find((opcion) => opcion.ruta === ubicacion.pathname)?.nombre
    || "Dashboard";

  return (
    <Box sx={{ display: "flex", minHeight: "100vh" }}>

      <Drawer
        variant="permanent"
        sx={{
          width: anchoMenu,
          flexShrink: 0,
          "& .MuiDrawer-paper": {
            width: anchoMenu,
            boxSizing: "border-box",
            backgroundColor: "#12345A",
            color: "white",
            border: "none",
          },
        }}
      >
        <Toolbar sx={{ gap: 1.5, py: 2, minHeight: "85px !important" }}>
          <SchoolIcon sx={{ fontSize: 38, color: "#90CAF9" }} />
          <Box>
            <Typography variant="h5" fontWeight="bold">SIGA</Typography>
            <Typography variant="caption">Gestión de Aprendices</Typography>
          </Box>
        </Toolbar>

        <Divider sx={{ borderColor: "#315477" }} />

        <List sx={{ px: 1.5, pt: 2 }}>
          {opciones.map((opcion) => (
            <ListItemButton
              key={opcion.ruta}
              component={NavLink}
              to={opcion.ruta}
              end={opcion.ruta === "/"}
              sx={{
                borderRadius: 2,
                mb: 0.7,
                color: "white",
                "&.active": {
                  backgroundColor: "#245486",
                },
                "&:hover": {
                  backgroundColor: "#1D456D",
                },
              }}
            >
              <ListItemIcon sx={{ color: "white", minWidth: 42 }}>
                {opcion.icono}
              </ListItemIcon>
              <ListItemText primary={opcion.nombre} />
            </ListItemButton>
          ))}
        </List>

        <Box sx={{ mt: "auto", p: 2 }}>
          <Divider sx={{ borderColor: "#315477", mb: 2 }} />
          <Typography variant="caption" color="#B9CCE0">
            Sistema Integral de Gestión
          </Typography>
          <Typography variant="caption" display="block" color="#B9CCE0">
            Versión 1.0
          </Typography>
        </Box>
      </Drawer>

      <Box sx={{ flexGrow: 1, minWidth: 0 }}>
        <AppBar
          position="static"
          elevation={0}
          sx={{
            backgroundColor: "white",
            color: "#12345A",
            borderBottom: "1px solid #E5EAF1",
          }}
        >
          <Toolbar sx={{ justifyContent: "space-between" }}>
            <Typography variant="h6">
              {moduloActual}
            </Typography>
            <Box sx={{ display: "flex", alignItems: "center", gap: 1 }}>
              <Avatar sx={{ bgcolor: "#12345A" }}>A</Avatar>
              <Typography variant="body2">Administrador</Typography>
            </Box>
          </Toolbar>
        </AppBar>

        <Box sx={{ p: { xs: 2, md: 4 } }}>
          <Routes>
            <Route path="/" element={<Dashboard />} />
            <Route path="/aprendices" element={<Aprendices />} />
            <Route path="/instructores" element={<Instructores />} />
            <Route path="/fichas" element={<Fichas />} />
            <Route path="/competencias" element={<Competencias />} />
            <Route path="/evaluaciones" element={<Evaluaciones />} />
            <Route path="/usuarios" element={<Usuarios />} />
          </Routes>
        </Box>
      </Box>
    </Box>
  );
}

export default function App() {
  return (
    <ThemeProvider theme={tema}>
      <CssBaseline />
      <BrowserRouter>
        <EstructuraSistema />
      </BrowserRouter>
    </ThemeProvider>
  );
}
