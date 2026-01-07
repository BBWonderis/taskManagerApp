import RecommentedCategories from "../components/RecommendedCategories";
import Sidebar from "../components/Sidebar";
import Tasks from "../components/Tasks";
import { useAuth } from "../hooks/useAuth";
import "../styles/mainPage.css";

export default function MainPage() {
  const { accessToken } = useAuth();

  return (
    <div className="app">
      <Sidebar />
      <div className="displayPage">
        <header>
          <input type="search" />
        </header>
        <RecommentedCategories />
        <Tasks />
      </div>
    </div>
  );
}
