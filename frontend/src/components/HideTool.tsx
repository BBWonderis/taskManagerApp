import hideIcon from "../assets/svg/hide-icon.svg";

export default function HideTool() {
  return (
    <div className="tool">
      <p>Hide</p>
      <img src={hideIcon} alt="hide" />
    </div>
  );
}
