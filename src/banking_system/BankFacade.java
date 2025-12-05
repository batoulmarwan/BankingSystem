//package banking_system;
//
//import accounts.Account;
//import adapters.PaymentGateway;
//import adapters.LegacyPaymentAdapter;
//import adapters.LegacyPaymentAPI;
//import notifications.NotificationSubject;
//import transactions.AutoApprovalHandler;
//import transactions.ManagerApprovalHandler;
//import transactions.TellerApprovalHandler;
//import transactions.TransactionService;
//import transactions.ApprovalHandler;
//import utils.AuditLog;
//
//import java.util.HashMap;
//import java.util.Map;
//
//public class BankFacade {
//    private final TransactionService txService;
//    private final NotificationSubject notifier;
//    private final ApprovalHandler approvalChain;
//    private final Map<String, Account> accounts = new HashMap<>();
//
//    public BankFacade() {
//        notifier = new NotificationSubject();
//        LegacyPaymentAPI legacyAPI = new LegacyPaymentAPI();
//        PaymentGateway gateway = new LegacyPaymentAdapter(legacyAPI);
//
//        // build approval chain: auto -> teller -> manager
//        AutoApprovalHandler auto = new AutoApprovalHandler(1000.0);
//        TellerApprovalHandler teller = new TellerApprovalHandler(10000.0);
//        ManagerApprovalHandler manager = new ManagerApprovalHandler();
//        auto.setNext(teller);
//        teller.setNext(manager);
//        approvalChain = auto;
//
//        txService = new TransactionService(approvalChain, notifier, gateway);
//    }
//
//    public void registerNotifier(notifications.NotificationObserver obs) {
//        notifier.addObserver(obs);
//    }
//
////    public void transfer(String from, String to, double amount) {
////        transactions.Transaction tx = new transactions.Transaction(from, to, amount);
////        AuditLog.log("Facade initiating transfer " + tx.id);
////        txService.process(tx);
////    }
//public void transfer(String fromId, String toId, double amount) {
//    // 1️⃣ استرجاع الحسابات
//    Account from = accounts.get(fromId); // تحتاج أن تضيف Map<String, Account> accounts
//    Account to = accounts.get(toId);
//
//    if (from == null || to == null) throw new RuntimeException("Invalid account");
//
//    // 2️⃣ تحديث الأرصدة
//    from.withdraw(amount);
//    to.deposit(amount);
//
//    // 3️⃣ إنشاء Transaction ومعالجته
//    transactions.Transaction tx = new transactions.Transaction(fromId, toId, amount);
//    AuditLog.log("Facade initiating transfer " + tx.id);
//    txService.process(tx);
//}
//    public void addAccount(Account account) {
//        accounts.put(account.getId(), account);
//    }
//
//    // other facade methods (create account, get balance, etc.) can be added here
//}
package banking_system;

import accounts.Account;
import adapters.PaymentGateway;
import adapters.LegacyPaymentAdapter;
import adapters.LegacyPaymentAPI;
import notifications.NotificationSubject;
import notifications.NotificationObserver;
import transactions.AutoApprovalHandler;
import transactions.ManagerApprovalHandler;
import transactions.TellerApprovalHandler;
import transactions.TransactionService;
import transactions.ApprovalHandler;
import utils.AuditLog;

import java.util.HashMap;
import java.util.Map;

public class BankFacade {
    private final TransactionService txService;
    private final NotificationSubject notifier;
    private final ApprovalHandler approvalChain;
    private final Map<String, Account> accounts = new HashMap<>();

    public BankFacade() {
        // 1️⃣ إعداد النظام للإشعارات
        notifier = new NotificationSubject();

        // 2️⃣ إعداد Payment Gateway (Legacy Adapter)
        LegacyPaymentAPI legacyAPI = new LegacyPaymentAPI();
        PaymentGateway gateway = new LegacyPaymentAdapter(legacyAPI);

        // 3️⃣ بناء Approval Chain: Auto -> Teller -> Manager
        AutoApprovalHandler auto = new AutoApprovalHandler(1000.0);
        TellerApprovalHandler teller = new TellerApprovalHandler(10000.0);
        ManagerApprovalHandler manager = new ManagerApprovalHandler();
        auto.setNext(teller);
        teller.setNext(manager);
        approvalChain = auto;

        // 4️⃣ إنشاء خدمة المعاملات
        txService = new TransactionService(approvalChain, notifier, gateway);
    }

    // ✅ إضافة Observer للإشعارات
    public void registerNotifier(NotificationObserver obs) {
        notifier.addObserver(obs);
    }

    // ✅ إضافة حساب إلى النظام
    public void addAccount(Account account) {
        accounts.put(account.getId(), account);
    }

    // ✅ تنفيذ تحويل بين حسابين
    public void transfer(String fromId, String toId, double amount) {
        Account from = accounts.get(fromId);
        Account to = accounts.get(toId);

        if (from == null || to == null)
            throw new RuntimeException("Invalid account: fromId or toId does not exist.");

        // تحديث الأرصدة
        from.withdraw(amount);
        to.deposit(amount);

        // إنشاء Transaction ومعالجته
        transactions.Transaction tx = new transactions.Transaction(fromId, toId, amount);
        AuditLog.log("Facade initiating transfer " + tx.getId());
        txService.process(tx);
    }

    // ✅ الحصول على حساب (مفيد للـ Main أو للاطلاع على الرصيد)
    public Account getAccount(String accountId) {
        return accounts.get(accountId);
    }
}
