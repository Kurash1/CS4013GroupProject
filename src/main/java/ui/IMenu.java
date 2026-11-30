package ui;

/**
 * A screen of the command-line interface. The application keeps one current
 * menu (see {@link app.App#menu}) and calls {@link #Open()} on it again and
 * again. A menu shows its options, reads the choice and then either does the
 * action itself or sets the next menu to show.
 *
 * @author Jesse Ranta
 * @see app.App
 */
public interface IMenu {
	/**
	 * Shows the menu, reads the user's choice and carries it out. To go to
	 * another menu, it sets {@link app.App#menu}.
	 *
	 * @throws Exception if an action of the menu fails
	 */
	public void Open() throws Exception;
}
