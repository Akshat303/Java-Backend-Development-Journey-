package code.enum1;

public class Main
{

	public static void main(String[] args)
	{
		PaymentStatus status = PaymentStatus.SUCCESS;
		System.out.println(status.name());

	}

}

enum PaymentStatus
	{

	SUCCESS, FAILED, PENDING

	}