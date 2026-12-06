#include <stdio.h>
#include <stdbool.h>

int main(void) {
    // Unusual coding convention for me (Isaac) but who cares
    int acc_num = 12345;
    int pass = 1234;
    double balance = 1000;
    bool acc_auth = false;
    bool acc_pass = false;
    bool user_exit = false;

    // Program start
    printf("Welcome to IDK's Banking System!\n");

    // Phase A to B: Account authentication
    do {
        printf("Please enter your account number.\n");
        int acc_att;
        scanf("%i", &acc_att);
        if (acc_att != acc_num) {
            printf("Incorrect number!\nPlease try again.\n");
            printf("\n");
        } else {
            printf("Correct number!\n");
            printf("\n");
            acc_auth = true;
        }
    } while (acc_auth == false);

    // Phase B to C: Password authentication
    do {
        printf("Please enter your password.\n");
        int pass_att;
        scanf("%i", &pass_att);
        if (pass_att != pass) {
            printf("Incorrect number!\nPlease try again.\n");
            printf("\n");
        } else {
            printf("Correct number!\n");
            printf("\n");
            acc_pass = true;
        }
    } while (acc_pass == false);

    // Phase C to end
    printf("=====================================\n");
    printf("        IDK's Banking System         \n");
    printf("=====================================\n");
    printf("\n");

    do {
        printf("Options:\n");

        const char *options[] = {
            "Check Balance",
            "Deposit",
            "Withdraw",
            "Exit",
        };

        int count = sizeof(options) / sizeof(options[0]);

        for (int i = 0; i < count; i++) {
            printf("%d. %s\n", i + 1, options[i]);
        }

        printf("Choose option: ");
        int choice;
        scanf("%i", &choice);

        switch (choice) {
        case 1:
            printf("Your balance is %.2f\n", balance);
            break;

        case 2: {
            int deposit = 0;
            bool valid_deposit = false;

            do {
                printf("Enter amount to deposit: ");
                if (scanf("%i", &deposit) != 1) {
                    printf("Please enter a valid number!\n");
                    int ch;
                    while ((ch = getchar()) != '\n' && ch != EOF) {
                    }
                } else if (deposit <= 0) {
                    printf("Deposit amount must be greater than 0.\n");
                } else {
                    valid_deposit = true;
                }
            } while (!valid_deposit);

            balance += deposit;
            printf("You have deposited %i.\n", deposit);
            printf("Your new balance: %.2f\n", balance);
            break;
        }

        case 3:{
            int withdraw = 0;
            bool valid_withdraw = false;

            do {
                printf("Enter amount to withdraw: ");
                if (scanf("%i", &withdraw) != 1) {
                    printf("Please enter a valid number!\n");
                    int ch;
                    while ((ch = getchar()) != '\n' && ch != EOF) {
                    }
                } else if (withdraw <= 0) {
                    printf("Withdrawal amount must be greater than 0.\n");
                } else if (withdraw > balance) {
                    printf("Insufficient funds! Current balance: %.2f\n", balance);
                } else {
                    valid_withdraw = true;
                }
            } while (!valid_withdraw);

            balance -= withdraw;
            printf("You have withdrawn %i.\n", withdraw);
            printf("Your new balance: %.2f\n", balance);
            break;
        }

        case 4:
            do {
                printf("Do you want to exit the system? (Y/n): ");
                char exit;
                scanf(" %c", &exit);
                if (exit == 'Y' || exit == 'y') {
                    printf("Thank you for banking with us!\n");
                    user_exit = true;
                } else if (exit == 'N' || exit == 'n') {
                    printf("Alright.\n");
                    break;
                } else {
                    printf("Huh? You have TWO CHOICES, BRO.\n");
                }
            } while (user_exit == false);
            break;

        default:
            printf("Please enter a valid number!\n");
            break;
        }

        printf("\n");
    } while (!user_exit);

    printf("Program terminated.");
    return 0;
}