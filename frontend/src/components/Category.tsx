import Sidebar from "./Sidebar";
import "../styles/category.css";
type SidebarProps = {
  title: string;
  imgLink: string;
};

export default function Category({ title, imgLink }: SidebarProps) {
  return (
    <div className="category">
      <p>{title}</p>
      <img src={imgLink} />
    </div>
  );
}
