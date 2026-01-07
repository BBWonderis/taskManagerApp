import type { TaskData } from "../types/taskDataTypes";
import "../styles/task.css";

export default function Task({ title, status, createdAt }: TaskData) {
  return (
    <li className="task">
      <div>
        <h3>{title}</h3>
      </div>
      <div>{status}</div>
      <div>{createdAt}</div>
    </li>
  );
}
