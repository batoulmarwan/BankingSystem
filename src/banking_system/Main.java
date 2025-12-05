//package banking_system;
//
//import accounts.CheckingAccount;
//import accounts.SavingsAccount;
//import accounts.state.ActiveState;
//import interest.SimpleInterestStrategy;
//import notifications.EmailNotifier;
//import notifications.SMSNotifier;
//
//public class Main {
//    public static void main(String[] args) {
//        BankFacade facade = new BankFacade();
//
//        // sample accounts
//      //  SavingsAccount sa = new SavingsAccount("SAV-001", new SimpleInterestStrategy(0.03));
//        SavingsAccount sa = new SavingsAccount("SAV-001", "Tamaraforit", new SimpleInterestStrategy(0.03));
//        sa.setState(new ActiveState());
//        sa.deposit(1000);
//
//      //  CheckingAccount ca = new CheckingAccount("CHK-001");
//        CheckingAccount ca = new CheckingAccount("CHK-001", "Tamaraforit");
//        ca.setState(new ActiveState());
//        ca.deposit(500);
//
//
//        facade.addAccount(sa);
//        facade.addAccount(ca);
//
//
//        // register notifiers
//        facade.registerNotifier(new EmailNotifier("tamaraforit@gmail.com"));
//        facade.registerNotifier(new SMSNotifier("+963939387014"));
//
//        // perform transfer
//        facade.transfer(sa.getId(), ca.getId(), 200);
//
//        System.out.println("Savings balance: " + sa.getBalance());
//        System.out.println("Checking balance: " + ca.getBalance());
//    }
//}
//package banking_system;
//
//import accounts.CheckingAccount;
//import accounts.SavingsAccount;
//import accounts.state.ActiveState;
//import interest.SimpleInterestStrategy;
//import notifications.EmailNotifier;
//import notifications.SMSNotifier;
//
//public class Main {
//    public static void main(String[] args) {
//        BankFacade facade = new BankFacade();
//
//        // 1️⃣ إنشاء الحسابات مع اسم المالك
//        CheckingAccount ca = new CheckingAccount("CHK-001", "Ali");
//        ca.setState(new ActiveState());
//        ca.deposit(500);
//
//        SavingsAccount sa = new SavingsAccount("SAV-001", "Tamaraforit", new SimpleInterestStrategy(0.03));
//        sa.setState(new ActiveState());
//        sa.deposit(1000);
//
//        // عرض الحالة الأولية
//        System.out.println("Checking ID: " + ca.getId() + ", Owner: " + ca.getOwnerName() + ", Balance: " + ca.getBalance());
//        System.out.println("Savings ID: " + sa.getId() + ", Owner: " + sa.getOwnerName() + ", Balance: " + sa.getBalance());
//
//        // تعديل اسم مالك حساب التوفير
//        sa.setOwnerName("Tamara");
//        System.out.println("Updated Savings Owner: " + sa.getOwnerName());
//
//        // 2️⃣ إضافة الحسابات للـFacade
//        facade.addAccount(sa);
//        facade.addAccount(ca);
//
//        // 3️⃣ تسجيل الـNotifiers
//        facade.registerNotifier(new EmailNotifier("tamaraforit@gmail.com"));
//        facade.registerNotifier(new SMSNotifier("+963939387014"));
//
//        // 4️⃣ تنفيذ تحويل
//        facade.transfer(sa.getId(), ca.getId(), 200);
//
//        // طباعة تفصيلية بعد التحويل
//
//        System.out.println("From Savings (Tamara) → New Balance: " + sa.getBalance());
//        System.out.println("To Checking (Ali) → New Balance: " + ca.getBalance());
//    }
//}
package banking_system;

import accounts.*;
import accounts.state.ActiveState;
import admin.Dashboard;
import admin.FullReportsService;
import customer.RecommendationEngine;
import customer.TicketManager;
import interest.LoanInterestStrategy;
import interest.SimpleInterestStrategy;
import transactions.*;
import utils.AuditLog;

import java.util.Arrays;

//public class Main {
//    public static void main(String[] args) {
//
//        // 1️⃣ إنشاء الحسابات
//        SavingsAccount sa = new SavingsAccount("SAV-001", "Tamara", new SimpleInterestStrategy(0.03));
//        sa.setState(new ActiveState());
//        sa.deposit(1000);
//
//        CheckingAccount ca = new CheckingAccount("CHK-001", "Ahmed");
//        ca.setState(new ActiveState());
//        ca.deposit(300);
//
//
//        // 2️⃣ Repository
//        AccountRepository repo = new AccountRepository();
//        repo.add(sa);
//        repo.add(ca);
//
//        // 3️⃣ Approval Chain
//        AutoApprovalHandler auto = new AutoApprovalHandler(100);
//        TellerApprovalHandler teller = new TellerApprovalHandler(500);
//        ManagerApprovalHandler manager = new ManagerApprovalHandler();
//        auto.setNext(teller);
//        teller.setNext(manager);
//
//        // 4️⃣ Template Method Processor
//        BankTransactionProcessor processor =
//                new BankTransactionProcessor(auto, repo);
//
//        // 5️⃣ تنفيذ تحويل: من Tamara → Ahmed
//        processor.executeTransfer("SAV-001", "CHK-001", 200);
//
//        // 6️⃣ عرض سجل العمليات
//        processor.printHistory();
//
//        // 7️⃣ عرض الأرصدة بعد التحويل
//        System.out.println("From Savings (Tamara) → New Balance: " + sa.getBalance());
//        System.out.println("To Checking (Ahmed) → New Balance: " + ca.getBalance());
//    }
//}
//public class Main {
//    public static void main(String[] args) {
//
//        // === 1️⃣ إنشاء الحسابات ===
//        SavingsAccount sa = new SavingsAccount("SAV-001", "Tamara", new SimpleInterestStrategy(0.03));
//        sa.setState(new ActiveState());
//        sa.deposit(1000);
//
//        CheckingAccount ca = new CheckingAccount("CHK-001", "Ahmed");
//        ca.setState(new ActiveState());
//        ca.deposit(300);
//
//        LoanInterestStrategy loanStrategy = new LoanInterestStrategy(0.05); // 5% interest
//        LoanAccount loan = new LoanAccount("LN-001", "Tamara", loanStrategy);
//        loan.setState(new ActiveState());
//        loan.deposit(5000);
//
//        InvestmentAccount invest = new InvestmentAccount("INV-001", "Ahmed", new SimpleInterestStrategy(0.07));
//        invest.setState(new ActiveState());
//        invest.deposit(2000);
//
//        // === 2️⃣ إنشاء Parent Account ===
//        AccountGroup parent = new AccountGroup("Parent-001");
//        parent.add(sa);
//        parent.add(ca);
//
//        // === 3️⃣ Repository / Storage ===
//        AccountRepository repo = new AccountRepository();
//        repo.add(sa);
//        repo.add(ca);
//        repo.add(loan);
//        repo.add(invest);
//        repo.add(parent);
//
//        // === 4️⃣ إعداد Approval Chain ===
//        AutoApprovalHandler auto = new AutoApprovalHandler(100);
//        TellerApprovalHandler teller = new TellerApprovalHandler(500);
//        ManagerApprovalHandler manager = new ManagerApprovalHandler();
//        auto.setNext(teller);
//        teller.setNext(manager);
//
//        // === 5️⃣ إنشاء Template Method Processor ===
//        BankTransactionProcessor processor = new BankTransactionProcessor(auto, repo);
//
//        // === 6️⃣ تنفيذ تحويل ===
//        System.out.println("Before transfer: SAV=" + sa.getBalance() + ", CHK=" + ca.getBalance());
//        processor.executeTransfer("SAV-001", "CHK-001", 200);
//        System.out.println("After transfer: SAV=" + sa.getBalance() + ", CHK=" + ca.getBalance());
//
//        // === 7️⃣ إيداع وسحب ===
//        System.out.println("Before withdraw/deposit: SAV=" + sa.getBalance() + ", CHK=" + ca.getBalance());
//        sa.deposit(50);
//        ca.withdraw(30);
//        System.out.println("After withdraw/deposit: SAV=" + sa.getBalance() + ", CHK=" + ca.getBalance());
//
//        // === 8️⃣ Transaction history & audit log ===
//        processor.printHistory();
//
//        // === 9️⃣ طباعة الأرصدة والحالات ===
//        System.out.println("Savings Tamara → Balance: " + sa.getBalance() + ", State: " + sa.getState().getClass().getSimpleName());
//        System.out.println("Checking Ahmed → Balance: " + ca.getBalance() + ", State: " + ca.getState().getClass().getSimpleName());
//        System.out.println("Loan Tamara → Balance: " + loan.getBalance() + ", State: " + loan.getState().getClass().getSimpleName());
//        System.out.println("Investment Ahmed → Balance: " + invest.getBalance() + ", State: " + invest.getState().getClass().getSimpleName());
//        System.out.println("Parent Account → Total Balance: " + parent.getBalance());
//    }
//}
//public class Main {
//    public static void main(String[] args) {
//
//        // === 1️⃣ إنشاء الحسابات ===
//        SavingsAccount sa = new SavingsAccount("SAV-001", "Tamara", new SimpleInterestStrategy(0.03));
//        sa.setState(new ActiveState());
//        sa.deposit(1000);
//
//        CheckingAccount ca = new CheckingAccount("CHK-001", "Ahmed");
//        ca.setState(new ActiveState());
//        ca.deposit(300);
//
//        LoanInterestStrategy loanStrategy = new LoanInterestStrategy(0.05); // 5% interest
//        LoanAccount loan = new LoanAccount("LN-001", "Tamara", loanStrategy);
//        loan.setState(new ActiveState());
//        loan.deposit(5000);
//
//        InvestmentAccount invest = new InvestmentAccount("INV-001", "Ahmed", new SimpleInterestStrategy(0.07));
//        invest.setState(new ActiveState());
//        invest.deposit(2000);
//
//        // === 2️⃣ إنشاء Parent Account ===
//        AccountGroup parent = new AccountGroup("Parent-001");
//        parent.add(sa);
//        parent.add(ca);
//
//        // === 3️⃣ Repository / Storage ===
//        AccountRepository repo = new AccountRepository();
//        repo.add(sa);
//        repo.add(ca);
//        repo.add(loan);
//        repo.add(invest);
//        repo.add(parent);
//
//        // === 4️⃣ إعداد Approval Chain ===
//        AutoApprovalHandler auto = new AutoApprovalHandler(100);
//        TellerApprovalHandler teller = new TellerApprovalHandler(500);
//        ManagerApprovalHandler manager = new ManagerApprovalHandler();
//        auto.setNext(teller);
//        teller.setNext(manager);
//
//        // === 5️⃣ إنشاء Template Method Processor ===
//        BankTransactionProcessor processor = new BankTransactionProcessor(auto, repo);
//
//        // === 6️⃣ إنشاء RecommendationEngine & TicketManager ===
//        RecommendationEngine rec = new RecommendationEngine();
//        TicketManager ticketManager = new TicketManager();
//
//        // === 7️⃣ تنفيذ تحويل ===
//        System.out.println("Before transfer: SAV=" + sa.getBalance() + ", CHK=" + ca.getBalance());
//        processor.executeTransfer("SAV-001", "CHK-001", 200);
//        System.out.println("After transfer: SAV=" + sa.getBalance() + ", CHK=" + ca.getBalance());
//
//        // عرض التوصيات بعد التحويل
//        rec.generateRecommendation(sa);
//        rec.generateRecommendation(ca);
//
//        // === 8️⃣ إيداع وسحب ===
//        System.out.println("Before withdraw/deposit: SAV=" + sa.getBalance() + ", CHK=" + ca.getBalance());
//        sa.deposit(50);
//        ca.withdraw(30);
//        System.out.println("After withdraw/deposit: SAV=" + sa.getBalance() + ", CHK=" + ca.getBalance());
//
//        // عرض التوصيات بعد الإيداع والسحب
//        rec.generateRecommendation(sa);
//        rec.generateRecommendation(ca);
//
//        // === 9️⃣ Transaction history & audit log ===
//        processor.printHistory();
//
//        // === 🔟 طباعة الأرصدة والحالات ===
//        System.out.println("Savings Tamara → Balance: " + sa.getBalance() + ", State: " + sa.getState().getClass().getSimpleName());
//        System.out.println("Checking Ahmed → Balance: " + ca.getBalance() + ", State: " + ca.getState().getClass().getSimpleName());
//        System.out.println("Loan Tamara → Balance: " + loan.getBalance() + ", State: " + loan.getState().getClass().getSimpleName());
//        System.out.println("Investment Ahmed → Balance: " + invest.getBalance() + ", State: " + invest.getState().getClass().getSimpleName());
//        System.out.println("Parent Account → Total Balance: " + parent.getBalance());
//
//        // === 1️⃣1️⃣ استخدام TicketManager ===
//        ticketManager.createTicket("Tamara", "Why my loan interest is high?");
//        ticketManager.createTicket("Ahmed", "How can I invest more?");
//        ticketManager.listTickets();
//        ticketManager.closeTicket(1);
//        ticketManager.listTickets();
//    }
//}
public class Main {
    public static void main(String[] args) {

        // === 1️⃣ إنشاء الحسابات ===
        SavingsAccount sa = new SavingsAccount("SAV-001", "Tamara", new SimpleInterestStrategy(0.03));
        sa.setState(new ActiveState());
        sa.deposit(1000);

        CheckingAccount ca = new CheckingAccount("CHK-001", "Ahmed");
        ca.setState(new ActiveState());
        ca.deposit(300);

        LoanInterestStrategy loanStrategy = new LoanInterestStrategy(0.05); // 5% interest
        LoanAccount loan = new LoanAccount("LN-001", "Tamara", loanStrategy);
        loan.setState(new ActiveState());
        loan.deposit(5000);

        InvestmentAccount invest = new InvestmentAccount("INV-001", "Ahmed", new SimpleInterestStrategy(0.07));
        invest.setState(new ActiveState());
        invest.deposit(2000);

        // === 2️⃣ Parent Account ===
        AccountGroup parent = new AccountGroup("Parent-001");
        parent.add(sa);
        parent.add(ca);

        // === 3️⃣ Repository / Storage ===
        AccountRepository repo = new AccountRepository();
        repo.add(sa); repo.add(ca); repo.add(loan); repo.add(invest); repo.add(parent);

        // === 4️⃣ Approval Chain ===
        AutoApprovalHandler auto = new AutoApprovalHandler(100);
        TellerApprovalHandler teller = new TellerApprovalHandler(500);
        ManagerApprovalHandler manager = new ManagerApprovalHandler();
        auto.setNext(teller);
        teller.setNext(manager);

        // === 5️⃣ Template Method Processor ===
        BankTransactionProcessor processor = new BankTransactionProcessor(auto, repo);

        // === 6️⃣ RecommendationEngine & TicketManager ===
        RecommendationEngine rec = new RecommendationEngine();
        TicketManager ticketManager = new TicketManager();

        // === 7️⃣ تنفيذ تحويل ===
        System.out.println("Before transfer: SAV=" + sa.getBalance() + ", CHK=" + ca.getBalance());
        processor.executeTransfer("SAV-001", "CHK-001", 200);
        System.out.println("After transfer: SAV=" + sa.getBalance() + ", CHK=" + ca.getBalance());

        // عرض التوصيات بعد التحويل
        rec.generateRecommendation(sa);
        rec.generateRecommendation(ca);

        // === 8️⃣ إيداع وسحب ===
        System.out.println("Before withdraw/deposit: SAV=" + sa.getBalance() + ", CHK=" + ca.getBalance());
        sa.deposit(50);
        ca.withdraw(30);
        System.out.println("After withdraw/deposit: SAV=" + sa.getBalance() + ", CHK=" + ca.getBalance());

        // عرض التوصيات بعد الإيداع والسحب
        rec.generateRecommendation(sa);
        rec.generateRecommendation(ca);

        // === 9️⃣ Transaction history & audit log ===
        processor.printHistory();

        // === 🔟 طباعة الأرصدة والحالات ===
        System.out.println("Savings Tamara → Balance: " + sa.getBalance() + ", State: " + sa.getState().getClass().getSimpleName());
        System.out.println("Checking Ahmed → Balance: " + ca.getBalance() + ", State: " + ca.getState().getClass().getSimpleName());
        System.out.println("Loan Tamara → Balance: " + loan.getBalance() + ", State: " + loan.getState().getClass().getSimpleName());
        System.out.println("Investment Ahmed → Balance: " + invest.getBalance() + ", State: " + invest.getState().getClass().getSimpleName());
        System.out.println("Parent Account → Total Balance: " + parent.getBalance());

        // === 1️⃣1️⃣ إدارة التذاكر ===
        ticketManager.createTicket("Tamara", "Why my loan interest is high?");
        ticketManager.createTicket("Ahmed", "How can I invest more?");
        ticketManager.listTickets();
        ticketManager.closeTicket(1);
        ticketManager.listTickets();

        // === 1️⃣2️⃣ Dashboard & Reports ===
        // === Dashboard ===
// بدلاً من processor.getTxService() سنمرر null أو لاستخدام history فقط
        Dashboard dashboard = new Dashboard(null, ticketManager, Arrays.asList(sa, ca, loan, invest, parent));
        dashboard.showSummary();

// === FullReportsService ===
        FullReportsService reports = new FullReportsService();

// بدلاً من تمرير processor (لأنه لا يوجد getTxService)، نمرر null أو نعدل generateTransactionReport لقبول processor
        reports.generateTransactionReport(Arrays.asList("TX-001","TX-002"), null);

// إذا لديك AuditLog مع getLogs()، استخدمه:
        reports.generateAuditReport(AuditLog.getLogs());
    }
}