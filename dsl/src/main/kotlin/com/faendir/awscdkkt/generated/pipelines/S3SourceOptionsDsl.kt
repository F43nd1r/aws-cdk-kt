package com.faendir.awscdkkt.generated.pipelines

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.pipelines.S3SourceOptions

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildS3SourceOptions(initializer: @AwsCdkDsl S3SourceOptions.Builder.() -> Unit = {}): S3SourceOptions = S3SourceOptions.Builder().apply(initializer).build()
