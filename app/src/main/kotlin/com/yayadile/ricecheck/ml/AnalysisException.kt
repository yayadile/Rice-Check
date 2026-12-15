package com.yayadile.ricecheck.ml

/**
 * Raised when a photo cannot be analysed (model missing, too few rice grains, ...).
 * The UI shows the message as-is and never fabricates numbers.
 */
class AnalysisException(message: String) : Exception(message)
