import axios from "axios";
import { useAuth } from "./useAuth";

export function useRefreshToken() {
  const { setAccessToken } = useAuth();
  return async () => {
    const res = await axios.post("http://localhost:8080/refresh", null, {
      withCredentials: true
    });
    const jwtToken = res.data.jwtToken;
    setAccessToken(jwtToken);
    return jwtToken;
  };
}
