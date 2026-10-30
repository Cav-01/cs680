package umbcs680.prime;

import java.util.Iterator;
import java.util.LinkedList;

public class SingletonPrimeGenerator {
	protected long from, to;
	protected LinkedList<Long> primes = new LinkedList<Long>();
	private static SingletonPrimeGenerator instance = null;

	// constructor logic had to be relocated to a helper function setRange() that runs upon
	// class instantiation, and also every time the client wants to change the from and to
	// values by calling getInstance(from, to)
	private SingletonPrimeGenerator(long from, long to){
		setRange(from, to);
	}
	// calling getInstance() a second time with different values will not create a new instance.
	public static SingletonPrimeGenerator getInstance(long from, long to) {
		if (instance == null) {
			instance = new SingletonPrimeGenerator(from, to);
		} else {
			instance.setRange(from, to);
		}
		return instance;
	}
	// former constructor logic
	private void setRange(long from, long to) {
		if(from >= 1 && to > from){
			this.from = from;
			this.to = to;
		}else{
			throw new RuntimeException("Wrong input values: from=" + from + " to=" + to);
		}
	}

	public LinkedList<Long> getPrimes(){ return primes; };
	
	protected boolean isEven(long n){
		if(n%2 == 0){ return true; }
		else{ return false; }
	}
	
	protected boolean isPrime(long n){
		// 1 or lower numbers are not prime. 
		if(n <= 1){ return false; }
		// Even numbers are not prime, except for 2.  
		if( n > 2 && isEven(n) ){ return false; }
		long i;
		// Find a number "i" that can divide "n" 
        for (i = (long) Math.sqrt(n); n%i != 0 && i >= 1; i--){}
        // If such a number "i" is found, n is not prime. Otherwise, n is prime. 
        if (i == 1){ return true; }
        else{ return false; }
	}

	public void generatePrimes(){
		// clears primes before running loop to avoid duplicates appearing after
		// multiple calls of generatePrimes().
		primes.clear();
		for (long n = from; n <= to; n++) {
			if( isPrime(n) ){ primes.add(n); }
        }
	}
	
	public static void main(String[] args) {
		SingletonPrimeGenerator gen = new SingletonPrimeGenerator(1, 100);
		gen.generatePrimes();
		LinkedList<Long> primes = gen.getPrimes();
		Iterator<Long> it = primes.iterator();
		while(it.hasNext()) {
			System.out.print(it.next() + ", ");
		}
		System.out.println("\n" + gen.getPrimes().size() + " primes are found.");								
	}	
}