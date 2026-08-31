package a01a;

import java.util.Optional;


public class LogicLogDecorator implements Logic {
    private final Logic delegate;
    private final Log log;

    public LogicLogDecorator(Logic delegate, Log log) {
        this.delegate = delegate;
        this.log = log;
    }

    @Override
    public Optional<Integer> hit(Position position) {
        Optional<Integer> result = delegate.hit(position);

        if (result.isPresent()) {
            log.info("Selezionata cella " + position + " - Valore: " + result.get());
        } else if (delegate.isOver()) {
            log.info("Termine del gioco: uscita dalla griglia.");
        } else {
            log.info("Movimento innescato / Avanzamento.");
        }

        return result;
    }

    @Override
    public Optional<Integer> getMark(Position position) {
        return delegate.getMark(position);
    }

    @Override
    public boolean isOver() {
        return delegate.isOver();
    }
}