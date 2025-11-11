package finance.command;

public class TimingCommandDecorator implements Command {
    private final Command wrappedCommand;

    public TimingCommandDecorator(Command wrappedCommand) {
        this.wrappedCommand = wrappedCommand;
    }

    @Override
    public void execute() {
        long startTime = System.currentTimeMillis();
        System.out.println("Starting command: " + wrappedCommand.getName());

        try {
            wrappedCommand.execute();
        } finally {
            long endTime = System.currentTimeMillis();
            System.out.println("Command '" + wrappedCommand.getName() + "' executed in " +
                    (endTime - startTime) + "ms");
        }
    }

    @Override
    public String getName() {
        return wrappedCommand.getName() + " (timed)";
    }
}
