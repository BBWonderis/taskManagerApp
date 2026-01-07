import EditTools from "./EditTools";
import { type TaskData, TaskData } from "../types/taskDataTypes";
import { useEffect, useState } from "react";
import { getUserTasks } from "../api/taskFunctions";
import { useAuth } from "../hooks/useAuth";
import Task from "../assets/Task";

export default function Tasks() {
  const { accessToken } = useAuth();
  const [userTasks, setUserTasks] = useState<TaskData[]>([]);
  useEffect(() => {
    const fetchTasks = async () => {
      try {
        const rest = await getUserTasks(accessToken);
        setUserTasks(rest.data);
      } catch {
        console.log("error");
      }
    };
    fetchTasks();
  }, []);

  return (
    <div>
      <EditTools />
      <h4>TODO</h4>
      <ul>
        {userTasks.map((task) => (
          <Task key={task.id.toString()} {...task} />
        ))}
      </ul>
    </div>
  );
}
