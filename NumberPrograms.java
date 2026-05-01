class NumberPrograms
{
	public static void isAutobiographical(int n) 
	{
		if(n>0)
		{
			int dc=0;
			int ds=0;
			int rem=0;
			for (int t=n;t>0;t=t/10)
			{
				rem=t%10;
				dc++;
				ds=ds+rem;
			}
			if(ds==dc)
			{
				System.out.println("the positive integer number is Autobiographical");
			}
			else 
			{
				System.out.println("the positive integer number is not Autobiographical");
			}
		}
		else
		{
			System.out.println("invalid");
		}
	}
	public static void isSpy(int n)
	{
		if(n>0)
		{
			int ds=0;
		    int dp=1;
		    int rem=0;
		    for (int t=n;t>0;t=t/10)
			{
				rem=t%10;
				ds=ds+rem;
				dp=dp*rem;
			}
			if(ds==dp)
			{
				System.out.println("the positive integer number is Spy");
			}
			else 
			{
				System.out.println("the positive integer number is not Spy");
			}
		}
		else
		{
			System.out.println("invalid");
		}
	}
	public static void isBeautiful(int n)
	{
		if(n>0)
		{
			int ec=0;
		    int oc=0;
		    int rem=0;
		    for (int t=n;t>0;t=t/10)
			{
				rem=t%10;
				if(rem%2==0)
				{
					ec++;
				}
				else
				{
					oc++;
				}
			}
			if(ec==oc)
			{
				System.out.println("the positive integer number is Beautiful");
			}
			else 
			{
				System.out.println("the positive integer number is not Beautiful");
			}
		}
		else
		{
			System.out.println("invalid");
		}
	}
	public static void isSuper(int n)
	{
		if(n>0)
		{
			int es=0;
		    int os=0;
		    int rem=0;
		    for (int t=n;t>0;t=t/10)
			{
				rem=t%10;
				if(rem%2==0)
				{
					es=es+rem;
				}
				else
				{
					os=os+rem;
				}
			}
			if(es==os)
			{
				System.out.println("the positive integer number is Super");
			}
			else 
			{
				System.out.println("the positive integer number is not Super");
			}
		}
		else
		{
			System.out.println("invalid");
		}
	}
	public static void isSpecial(int n)
	{
		if(n>0)
		{
			int ds=0;
		    int dp=1;
		    int sum=0;
		    int rem=0;
		    for (int t=n;t>0;t=t/10)
			{
				rem=t%10;
				{
					ds=ds+rem;
				    dp=dp*rem;
				}
			}
			sum=ds+dp;

			if(sum==n)
			{
				System.out.println("the positive integer number is Special");
			}
			else 
			{
				System.out.println("the positive integer number is not Special");
			}
		}
		else
		{
			System.out.println("invalid");
		}
	}
	public static void isNeon(int n) 
	{
		if(n>0)
		{
			int rem=0;
			int ds=0;
			int t=n;
			t=n*n;
			for(int c=t;c>0;c=c/10)
			{
				rem=c%10;
				ds=ds+rem;
			}

			if(n==ds)
			{
				System.out.println("the positive integer number is Neon");
			}
			else 
			{
				System.out.println("the positive integer number is not Neon");
			}
		}
		else
		{
			System.out.println("invalid");
		}
	}
	public static void isPrimeOrComposite(int n)
	{
		if(n>0)
		{
			if(n%2!=0)
			{
				System.out.println("the number is prime number");
			}
			else
			{
				System.out.println("the number is Composite number");
			}

		}
		else
		{
			System.out.println("invalid");
		}
	}
	public static void isPalindrome(int n)
	{
		if(n>0)
		{
			int t=n;
			int rem=0;
			int i=0;
			while(n!=0)
			{
				i=n%10;
				rem=(rem*10)+i;
				n=n/10;
			}
			if(t==rem)
			{
				System.out.println("the given number is palindrome number");
			}
			else
			{
				System.out.println("the given number is not palindrome number");
			}

		}
		else
		{
			System.out.println("invalid");
		}
	}
	public static void isXylemOrPhloem(int n)
	{
		if(n>0)
		{
			int r=0,temp=0;
			int extremeDS=0;
			int meanDS=0;
			temp=n;
			while(temp>0)
			{
				r=temp%10;
				if(temp==n||temp<10)
				{
					extremeDS =extremeDS+r;
				}
				else
				{
					meanDS = meanDS+r;
				}
				temp=temp/10;
			}
			if(extremeDS==meanDS)
			{
				System.out.println("the given number is Xylem");
			}
			else
			{
				System.out.println("the given number is Phloem");
			}
		}
		else
		{
			System.out.println("invalid");
		}	
	}	
	public static void isHandsome(int n)
	{
		if(n>0)
		{
			int lastDigit=n%10;
			int digits=n/10;
			int sum=0;
			while(digits>0)
			{
				sum=sum+digits%10;
				digits=digits/10;
			}
			if(sum==lastDigit)
			{
				System.out.println("the given number is Handsome number");
			}
			else
			{
				System.out.println("the given number is not Handsome number");
			}
		}
		else
		{
			System.out.println("invalid");
		}
	}
}



