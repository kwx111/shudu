package hlc.shudu.src;

/*
 * Sudoku helper class, provides sudoku generation algorithm
 */
public class ShuduHelper {
	private static int[][] maps = new int[9][9];

	private static int[] canPutSum = new int[9];
	static int[] used = new int[9];
	static boolean isOk = true;

	/*
	 * Get the sudoku map
	 */
	public static int[][] getMap() {

		do{
			isOk = true;
			initMaps();
		}while(!isOk);
		return maps;
	}

	/*
	 * Initialize maps
	 */
	private static void initMaps() {
		// Initialize the map array with no numbers
		for (int i = 0; i < 9; i++) {
			for (int j = 0; j < 9; j++) {
				maps[i][j] = -1;
			}
		}

		// Fill numbers 1~9
		for (int num = 1; num <= 9; num++) {
			for (int i = 0; i < 9; i++) {
				used[i] = -1;
				canPutSum[i] = -1;
			}
			// Traverse each small grid in the big grid
			for (int i = 0; i < 9; i++) {
				if (canPutSum[i]==-1) {
					canPutSum[i] = getCanPutSum(i, num);
				}
				if (canPutSum[i]==1) {
					used[i] = -1;
				}

				if (canPutSum[i] == 0) {
					canPutSum[i] = -1;
					used[i] = -1;
					// If the current small grid cannot place num, backtrack to previous small grid
					if (i > 0) {
						// Clear the position of num in the previous grid
						if (used[i-1]!=-1) {
							//maps[(int) (Math.floor(used[i-1]/3)+Math.floor((i-1)/3)*3)][used[i-1]%3+((i-1)%3)*3]=-1;
							clearNum(i - 1, num);
						}
						// i minus 2 because for loop will increment by 1
						i -= 2;
						continue;
					} else {
						isOk = false;
						return;
					}
				} else {
					// Place num in current small grid
					boolean flag = false;
					while (!flag) {
						int j = (int) (Math.random() * 9);
						// Current small grid row
						int ii = (i / 3) * 3 + j / 3;
						// Current small grid column
						int jj = (i % 3) * 3 + j % 3;
						//System.out.println("num:"+num+"\tii:"+ii+"\tjj:"+jj);
						// If position can place num
						if (maps[ii][jj] == -1 && j!=used[i] && isCanPut(ii, jj, num)) {
							maps[ii][jj] = num;
							used[i] = j;
							canPutSum[i] -= 1;
							flag = true;
						}

					}
				}

			}
		}

	}

	/*
	 * Clear num in the i-th small grid
	 */
	private static void clearNum(int i, int num) {
		for (int j = 0; j < 9; j++) {
			// Current small grid row
			int ii = (i / 3) * 3 + j / 3;
			// Current small grid column
			int jj = (i % 3) * 3 + j % 3;
			// Check if current position can be placed
			if (maps[ii][jj] == num) {
				maps[ii][jj] = -1;
			}
		}

	}

	/*
	 * Get the count of positions that can place num in current small grid
	 */
	private static int getCanPutSum(int i, int num) {
		int sum = 0;
		// Traverse small grid
		for (int j = 0; j < 9; j++) {
			// Current small grid row
			int ii = (i / 3) * 3 + j / 3;
			// Current small grid column
			int jj = i % 3 * 3 + j % 3;
			// Check if current position can be placed
			if (maps[ii][jj] == -1 && isCanPut(ii, jj, num)) {
				++sum;
			}
		}

		return sum;

	}

	/*
	 * Check if position (ii, jj) can place num
	 */
	private static boolean isCanPut(int ii, int jj, int num) {
		// Check if same row or column has same number, return false if yes
		for (int i = 0; i < 9; i++) {
			if (maps[ii][i] == num) {
				return false;
			}
			if (maps[i][jj] == num) {
				return false;
			}
		}
		return true;
	}
}
