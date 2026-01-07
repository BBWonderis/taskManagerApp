import FilterTool from "./FilterTool";
import HideTool from "./HideTool";
import SortTool from "./SortTool";
import "../styles/editTools.css";
export default function EditTools() {
  return (
    <div className="tools">
      <FilterTool />
      <SortTool />
      <HideTool />
    </div>
  );
}
