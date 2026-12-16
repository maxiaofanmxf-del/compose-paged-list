package io.github.maxiaofanmxf.paged.util

import androidx.compose.animation.core.AnimationState
import androidx.compose.animation.core.DecayAnimationSpec
import androidx.compose.animation.core.animateDecay
import androidx.compose.animation.core.exponentialDecay
import androidx.compose.foundation.gestures.FlingBehavior
import androidx.compose.foundation.gestures.ScrollScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalViewConfiguration
import kotlin.math.abs
import kotlin.math.sign

/**
 * @param frictionMultiplier 减速摩擦力度，松手后滑多远、怎么停下来; 越大 → 减速越快 → 滑得短、停得快;
 * @param maxVelocityFraction 滑动速度峰值, 越大越快;
 */
@Composable
fun rememberFrictionFlingBehavior(
    frictionMultiplier: Float = 1f,
    maxVelocityFraction: Float = 1f,
): FlingBehavior {
    /*
    * systemMaxVelocity: 允许的最大 fling 速度;
    * maxVelocityFraction: 最大初始速度比例;
    * expectMaxVelocity 期望的最大初始速度；
    */
    val systemMaxVelocity = LocalViewConfiguration.current.maximumFlingVelocity
    val expectMaxVelocity = systemMaxVelocity * maxVelocityFraction.coerceAtLeast(0f)

    val decay = remember(frictionMultiplier) {
        /* 指数衰变 */
        exponentialDecay<Float>(
            frictionMultiplier = frictionMultiplier.coerceAtLeast(0.01f),
            absVelocityThreshold = 50f, // 当动画速度绝对值低于 50 像素/秒时，衰减动画自动停止
        )
    }
    return remember(decay, expectMaxVelocity) {
        FrictionFlingBehavior(
            flingDecay = decay,
            absoluteMaxVelocity = expectMaxVelocity,
        )
    }
}

/**
 * 惯性滚动行为规范
 * @param flingDecay 松手后速度如何随时间衰减的“物理规则”
 * @param absoluteMaxVelocity Fling的初始速度上限
 */
private class FrictionFlingBehavior(
    private val flingDecay: DecayAnimationSpec<Float>,
    private val absoluteMaxVelocity: Float,
) : FlingBehavior {
    /** 惯性滚动的执行体 */
    override suspend fun ScrollScope.performFling(initialVelocity: Float): Float {
        /* 速度过小直接返回原速度 */
        if (abs(x = initialVelocity) <= 1f) return initialVelocity

        /* velocityLeft 剩余速度 */
        var velocityLeft = if (abs(x = initialVelocity) > absoluteMaxVelocity) sign(x = initialVelocity) * absoluteMaxVelocity // 如果超过速度限制，就返回带方向的最大速度
        else initialVelocity

        /* animateDecay 衰减动画 */
        var lastValue = 0f
        AnimationState(
            initialValue = 0f,
            initialVelocity = velocityLeft,
        ).animateDecay(animationSpec = flingDecay) {    // 根据衰减规律，回调动画积累的像素数
            val delta = value - lastValue               // 得到某一帧的像素增量
            val consumed = scrollBy(delta)      // 将像素增量，通过scrollBy运用到实际滚动中去，并返回实际消耗的像素数 consumed
            lastValue = value
            velocityLeft = this.velocity                // 衰减之后的速度
            if (abs(delta - consumed) > 3f) {       // 停止滑动: 期望增量和实际消耗的像素数不一致
                cancelAnimation()
            }
        }
        return velocityLeft
    }
}
