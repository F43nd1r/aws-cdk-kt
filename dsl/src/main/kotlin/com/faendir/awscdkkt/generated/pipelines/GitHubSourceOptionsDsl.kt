package com.faendir.awscdkkt.generated.pipelines

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.pipelines.GitHubSourceOptions

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildGitHubSourceOptions(initializer: @AwsCdkDsl GitHubSourceOptions.Builder.() -> Unit = {}): GitHubSourceOptions = GitHubSourceOptions.Builder().apply(initializer).build()
