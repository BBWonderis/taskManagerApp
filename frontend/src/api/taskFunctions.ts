import api from "./api";

export async function getUserTasks(accessToken: string) {
  const res = await api.get("/tasks", {
    headers: { Authorization: `Bearer ${accessToken}` }
  });
  return res;
}
