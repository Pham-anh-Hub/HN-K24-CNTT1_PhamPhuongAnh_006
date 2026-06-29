
// Code TransferService đã được tái cấu trúc
public class TransferService {
    private final TransferStrategyFactory transferFactory;
    private final NotificationStrategy notification;

    public TransferService(
            TransferStrategyFactory transferFactory,
            NotificationStrategy notification) {

        this.transferFactory = transferFactory;
        this.notification = notification;
    }

    public Transaction processTransfer(
            Account sender,
            Account receiver,
            double amount,
            String type) {

        if(sender.getBalance() < amount){
            throw new RuntimeException(
                    "Insufficient balance");
        }

        TransferStrategy strategy =
                transferFactory.get(type);

        double fee =
                strategy.calculateFee(amount);

        strategy.transfer(sender,
                receiver,
                amount);

        Transaction tx =
                new Transaction(
                        sender,
                        receiver,
                        amount,
                        fee,
                        "SUCCESS");

        notification.notify(sender, tx);

        return tx;
    }

}