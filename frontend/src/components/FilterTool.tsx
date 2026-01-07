import filterIcon from "../assets/svg/filter-icon.svg";

export default function FilterTool() {
  return (
    <div className="tool">
      <p>Filter</p>
      <img src={filterIcon} alt="filter" />
    </div>
  );
}
