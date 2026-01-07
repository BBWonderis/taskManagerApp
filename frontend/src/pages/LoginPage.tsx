import { useForm } from "react-hook-form";
import { useAuth } from "../hooks/useAuth";
import { useNavigate } from "react-router-dom";

import { login } from "../api/userAuth";
import type { LoginData } from "../types/userDataTypes";

export default function LoginPage() {
  const { setAccessToken } = useAuth();
  const navigate = useNavigate();
  const {
    register,
    handleSubmit,
    setError,
    formState: { errors }
  } = useForm<LoginData>();

  const onSubmit = handleSubmit(async (data) => {
    try {
      const res = await login(data);
      const jwtToken = res.data;
      setAccessToken(jwtToken);
      navigate("/app");
    } catch (error) {
      console.log(error);

      const errorMessage = error.response.data.detail;

      switch (errorMessage) {
        case "USER NOT FOUND": {
          setError("username", {
            message: errorMessage
          });
          break;
        }
        case "WRONG PASSWORD": {
          setError("password", {
            message: errorMessage
          });
          break;
        }
        default: {
          setError("root", {
            message: errorMessage
          });
        }
      }
    }
  });

  return (
    <form onSubmit={onSubmit}>
      <input
        {...register("username", { required: "Enter username" })}
        placeholder="username"
      />
      <p>{errors.username?.message}</p>
      <input
        {...register("password", { required: "Enter password" })}
        placeholder="username"
        type="password"
      />
      <p>{errors.password?.message}</p>
      <input type="submit" />
      <p>{errors.root?.message}</p>
    </form>
  );
}
