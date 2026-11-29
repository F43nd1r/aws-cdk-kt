package com.faendir.awscdkkt.generated.services.stepfunctions.tasks

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.stepfunctions.tasks.S3DataSource

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildS3DataSource(initializer: @AwsCdkDsl S3DataSource.Builder.() -> Unit = {}): S3DataSource = S3DataSource.Builder().apply(initializer).build()
