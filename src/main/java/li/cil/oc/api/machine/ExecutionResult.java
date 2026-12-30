package li.cil.oc.api.machine;

public abstract class ExecutionResult {
    public static final class Sleep extends ExecutionResult {
        public final int ticks;
        public Sleep(int ticks) { this.ticks = ticks; }
    }

    public static final class SynchronizedCall extends ExecutionResult {}

    public static final class Shutdown extends ExecutionResult {
        public final boolean reboot;
        public Shutdown(boolean reboot) { this.reboot = reboot; }
    }

    public static final class Error extends ExecutionResult {
        public final String message;
        public Error(String message) { this.message = message; }
    }
}
