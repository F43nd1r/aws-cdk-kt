package com.faendir.awscdkkt.generated.services.codepipeline

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.codepipeline.GitPullRequestFilter

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildGitPullRequestFilter(initializer: @AwsCdkDsl GitPullRequestFilter.Builder.() -> Unit = {}): GitPullRequestFilter = GitPullRequestFilter.Builder().apply(initializer).build()
