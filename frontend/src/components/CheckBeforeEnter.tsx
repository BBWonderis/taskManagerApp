import { useEffect, useRef, useState, type ReactNode } from "react";
import { Navigate } from "react-router-dom";
import { useAuth } from "../hooks/useAuth";
import { useRefreshToken } from "../hooks/useRefreshToken";
import { validateAccess } from "../api/userAuth";

export default function CheckBeforeEnter({
  children
}: {
  children: ReactNode;
}) {
  const { accessToken } = useAuth();
  const refresh = useRefreshToken();
  const [hasAccess, setHasAccess] = useState<boolean | null>(null);
  const running = useRef(false);

  useEffect(() => {
    if (running.current) return;

    const run = async () => {
      if (!accessToken) {
        try {
          const jwtToken = await refresh();
          validateAccess(jwtToken);
          setHasAccess(true);
        } catch {
          setHasAccess(false);
        } finally {
          running.current = false;
        }
        return;
      }

      try {
        validateAccess(accessToken);
        setHasAccess(true);
      } catch {
        const jwtToken = await refresh();
        try {
          validateAccess(jwtToken);
          setHasAccess(true);
        } catch {
          setHasAccess(false);
        } finally {
          running.current = false;
        }
      }
    };
    running.current = true;
    run();
  }, [accessToken, refresh]);

  if (hasAccess === null) {
    return <p>LOADING</p>;
  }

  return hasAccess ? children : <Navigate to={"/login"} replace />;
}
