import api from "./api";
import type { LoginData, RegisterData } from "../types/userDataTypes";

export async function logout(accessToken: string | null) {
  await api.post("/logout_user", null, {
    headers: { Authorization: `Bearer ${accessToken}` }
  });
}

export async function login(data: LoginData) {
  const res = await api.post("/login", data, { withCredentials: true });
  return res.data;
}

export async function validateAccess(accessToken: string) {
  await api.get("/isvalid", {
    headers: { Authorization: `Bearer ${accessToken}` }
  });
}

export async function createUser(data: RegisterData) {
  const res = await api.post("/register", data, { withCredentials: true });
  return res.data;
}
