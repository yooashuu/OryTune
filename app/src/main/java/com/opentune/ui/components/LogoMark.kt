package com.opentune.ui.components

import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.PathParser

/**
 * The OpenTune mark as path data in the launcher icon's 108 by 108 space,
 * the same shape as res/drawable/ic_launcher_foreground.xml, for drawing it
 * at any size (the opening animation zooms into it).
 */
internal const val MARK_VIEWPORT = 108f

internal const val MARK_PATH_DATA = "M67,42 L68.5,27 Q69,23 72,26 C78,31 90,30 84,43 L81,46 C84,39 77,39 73,36 L74,56 A22.5,22.5 0 1,1 67,42 Z M65,60 A11.5,11.5 0 1,0 42,60 A11.5,11.5 0 1,0 65,60 Z M49,53 Q49,51 51,52 L61,59 Q62,60 61,61 L51,68 Q49,69 49,67 Z"

/** The mark as a [Path] in [MARK_VIEWPORT] units. */
internal fun markPath(): Path = PathParser().parsePathString(MARK_PATH_DATA).toPath()
