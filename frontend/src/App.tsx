import RegisterPage from "./pages/RegisterPage";
import LoginPage from "./pages/LoginPage";
import { BrowserRouter, Route, Routes } from "react-router-dom";
import MainPage from "./pages/MainPage";
import CheckBeforeEnter from "./components/CheckBeforeEnter";
function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/login" element={<LoginPage />} />
        <Route path="/register" element={<RegisterPage />} />
        <Route
          path="/app"
          element={
            <CheckBeforeEnter>
              <MainPage />
            </CheckBeforeEnter>
          }
        />
      </Routes>
    </BrowserRouter>
  );
}

export default App;
