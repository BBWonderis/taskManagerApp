import { useForm } from "react-hook-form";
import { useNavigate } from "react-router-dom";
import { useAuth } from "../hooks/useAuth";
import type { RegisterData } from "../types/userDataTypes";
import { createUser } from "../api/userAuth";

export default function RegisterPage() {
  const {
    register,
    handleSubmit,
    setError,
    formState: { errors }
  } = useForm<RegisterData>();
  const navigate = useNavigate();
  const { setAccessToken } = useAuth();
  const submit = async (userData: RegisterData) => {
    try {
      const res = await createUser(userData);
      const jwtToken = res.jwtToken;
      setAccessToken(jwtToken);
      navigate("/app");
    } catch (e) {
      const msg = e.response.data.detail;
      switch (msg) {
        case "EMAIL IS ALREADY USED": {
          setError("email", { message: msg });
          break;
        }
        case "USERNAME ALREADY EXISTS": {
          setError("username", { message: msg });
          break;
        }
        default: {
          setError("root", { message: msg });
        }
      }
    }
  };
  return (
    <form onSubmit={handleSubmit(submit)}>
      <input
        {...register("name", {
          required: "Enter name",
          minLength: {
            value: 2,
            message: "Name must be at least 2 characters"
          },
          maxLength: {
            value: 20,
            message: "Name can't have more then 20 characters"
          },
          pattern: {
            value: /^[a-zA-Z]+[-'s]?[a-zA-Z ]+$/,
            message: "Name can contaion only alphabet characters"
          }
        })}
        placeholder="username"
      />
      <p>{errors.name?.message}</p>

      <input
        {...register("surname", {
          required: "Enter surname",
          minLength: {
            value: 2,
            message: "Surname must be at least 2 characters"
          },

          maxLength: {
            value: 20,
            message: "Surname can't have more then 20 characters"
          },
          pattern: {
            value: /^[a-zA-Z]+[a-zA-Z ]+$/,
            message: "Surame can contaion only alphabet characters"
          }
        })}
        placeholder="surname"
      />
      <p>{errors.surname?.message}</p>

      <input
        {...register("username", {
          required: "Enter username",
          minLength: {
            value: 6,
            message: "Username must be at least 6 characters"
          },
          maxLength: {
            value: 20,
            message: "Username can't have more then 20 characters"
          }
        })}
        placeholder="username"
      />
      <p>{errors.username?.message}</p>

      <input type="email" {...register("email")} placeholder="email" />
      <p>{errors.email?.message}</p>

      <input
        {...register("password", {
          required: "Enter password",
          minLength: {
            value: 8,
            message: "Password must be at least 8 characters"
          },
          pattern: {
            value: /^(?=.*[0-9].*[0-9])(?=.*[a-z])(?=.*[A-Z]).*$/,
            message:
              "Password must contain at least 2 numbers, 1 small and 1 capital letter"
          }
        })}
        type="password"
        placeholder="password"
      />
      <p>{errors.password?.message}</p>

      <input
        {...register("confirmPassword", {
          required: "Confirm password",
          minLength: {
            value: 8,
            message: "Password must be at least 8 characters"
          },
          pattern: {
            value: /^(?=.*[0-9].*[0-9])(?=.*[a-z])(?=.*[A-Z]).*$/,
            message:
              "Password must contain at least 2 numbers, 1 small and 1 capital letter"
          }
        })}
        type="password"
        placeholder="confrim password"
      />
      <p>{errors.confirmPassword?.message}</p>

      <input type="submit" />
    </form>
  );
}
