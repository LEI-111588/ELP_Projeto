// Generated from C:/Users/crvma/IdeaProjects/ELP_Projeto/src/main/Grammar.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link GrammarParser}.
 */
public interface GrammarListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link GrammarParser#template}.
	 * @param ctx the parse tree
	 */
	void enterTemplate(GrammarParser.TemplateContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#template}.
	 * @param ctx the parse tree
	 */
	void exitTemplate(GrammarParser.TemplateContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#item}.
	 * @param ctx the parse tree
	 */
	void enterItem(GrammarParser.ItemContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#item}.
	 * @param ctx the parse tree
	 */
	void exitItem(GrammarParser.ItemContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#simpleCommand}.
	 * @param ctx the parse tree
	 */
	void enterSimpleCommand(GrammarParser.SimpleCommandContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#simpleCommand}.
	 * @param ctx the parse tree
	 */
	void exitSimpleCommand(GrammarParser.SimpleCommandContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#whenBlock}.
	 * @param ctx the parse tree
	 */
	void enterWhenBlock(GrammarParser.WhenBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#whenBlock}.
	 * @param ctx the parse tree
	 */
	void exitWhenBlock(GrammarParser.WhenBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#otherwisePart}.
	 * @param ctx the parse tree
	 */
	void enterOtherwisePart(GrammarParser.OtherwisePartContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#otherwisePart}.
	 * @param ctx the parse tree
	 */
	void exitOtherwisePart(GrammarParser.OtherwisePartContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#foreachBlock}.
	 * @param ctx the parse tree
	 */
	void enterForeachBlock(GrammarParser.ForeachBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#foreachBlock}.
	 * @param ctx the parse tree
	 */
	void exitForeachBlock(GrammarParser.ForeachBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#endCommand}.
	 * @param ctx the parse tree
	 */
	void enterEndCommand(GrammarParser.EndCommandContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#endCommand}.
	 * @param ctx the parse tree
	 */
	void exitEndCommand(GrammarParser.EndCommandContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#showCommand}.
	 * @param ctx the parse tree
	 */
	void enterShowCommand(GrammarParser.ShowCommandContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#showCommand}.
	 * @param ctx the parse tree
	 */
	void exitShowCommand(GrammarParser.ShowCommandContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#saveCommand}.
	 * @param ctx the parse tree
	 */
	void enterSaveCommand(GrammarParser.SaveCommandContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#saveCommand}.
	 * @param ctx the parse tree
	 */
	void exitSaveCommand(GrammarParser.SaveCommandContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#whenCommand}.
	 * @param ctx the parse tree
	 */
	void enterWhenCommand(GrammarParser.WhenCommandContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#whenCommand}.
	 * @param ctx the parse tree
	 */
	void exitWhenCommand(GrammarParser.WhenCommandContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#foreachCommand}.
	 * @param ctx the parse tree
	 */
	void enterForeachCommand(GrammarParser.ForeachCommandContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#foreachCommand}.
	 * @param ctx the parse tree
	 */
	void exitForeachCommand(GrammarParser.ForeachCommandContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(GrammarParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(GrammarParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#comparison}.
	 * @param ctx the parse tree
	 */
	void enterComparison(GrammarParser.ComparisonContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#comparison}.
	 * @param ctx the parse tree
	 */
	void exitComparison(GrammarParser.ComparisonContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#additive}.
	 * @param ctx the parse tree
	 */
	void enterAdditive(GrammarParser.AdditiveContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#additive}.
	 * @param ctx the parse tree
	 */
	void exitAdditive(GrammarParser.AdditiveContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#multiplicative}.
	 * @param ctx the parse tree
	 */
	void enterMultiplicative(GrammarParser.MultiplicativeContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#multiplicative}.
	 * @param ctx the parse tree
	 */
	void exitMultiplicative(GrammarParser.MultiplicativeContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#primary}.
	 * @param ctx the parse tree
	 */
	void enterPrimary(GrammarParser.PrimaryContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#primary}.
	 * @param ctx the parse tree
	 */
	void exitPrimary(GrammarParser.PrimaryContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#variable}.
	 * @param ctx the parse tree
	 */
	void enterVariable(GrammarParser.VariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#variable}.
	 * @param ctx the parse tree
	 */
	void exitVariable(GrammarParser.VariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#relOp}.
	 * @param ctx the parse tree
	 */
	void enterRelOp(GrammarParser.RelOpContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#relOp}.
	 * @param ctx the parse tree
	 */
	void exitRelOp(GrammarParser.RelOpContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#addOp}.
	 * @param ctx the parse tree
	 */
	void enterAddOp(GrammarParser.AddOpContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#addOp}.
	 * @param ctx the parse tree
	 */
	void exitAddOp(GrammarParser.AddOpContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#mulOp}.
	 * @param ctx the parse tree
	 */
	void enterMulOp(GrammarParser.MulOpContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#mulOp}.
	 * @param ctx the parse tree
	 */
	void exitMulOp(GrammarParser.MulOpContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#text}.
	 * @param ctx the parse tree
	 */
	void enterText(GrammarParser.TextContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#text}.
	 * @param ctx the parse tree
	 */
	void exitText(GrammarParser.TextContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#textToken}.
	 * @param ctx the parse tree
	 */
	void enterTextToken(GrammarParser.TextTokenContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#textToken}.
	 * @param ctx the parse tree
	 */
	void exitTextToken(GrammarParser.TextTokenContext ctx);
}