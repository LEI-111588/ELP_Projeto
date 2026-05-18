// Generated from C:/Users/crvma/IdeaProjects/ELP_Projeto/src/main/Grammar.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link GrammarParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface GrammarVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link GrammarParser#template}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplate(GrammarParser.TemplateContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#item}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitItem(GrammarParser.ItemContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#simpleCommand}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleCommand(GrammarParser.SimpleCommandContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#whenBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhenBlock(GrammarParser.WhenBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#otherwisePart}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOtherwisePart(GrammarParser.OtherwisePartContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#foreachBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForeachBlock(GrammarParser.ForeachBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#endCommand}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEndCommand(GrammarParser.EndCommandContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#showCommand}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShowCommand(GrammarParser.ShowCommandContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#saveCommand}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSaveCommand(GrammarParser.SaveCommandContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#whenCommand}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhenCommand(GrammarParser.WhenCommandContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#foreachCommand}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForeachCommand(GrammarParser.ForeachCommandContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(GrammarParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#comparison}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComparison(GrammarParser.ComparisonContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#additive}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdditive(GrammarParser.AdditiveContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#multiplicative}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMultiplicative(GrammarParser.MultiplicativeContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#primary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimary(GrammarParser.PrimaryContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#variable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariable(GrammarParser.VariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#relOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelOp(GrammarParser.RelOpContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#addOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddOp(GrammarParser.AddOpContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#mulOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMulOp(GrammarParser.MulOpContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#text}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitText(GrammarParser.TextContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#textToken}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTextToken(GrammarParser.TextTokenContext ctx);
}