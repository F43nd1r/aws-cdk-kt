package com.faendir.awscdkkt.generated.services.stepfunctions

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.stepfunctions.S3ObjectsItemReader

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildS3ObjectsItemReader(initializer: @AwsCdkDsl S3ObjectsItemReader.Builder.() -> Unit = {}): S3ObjectsItemReader = S3ObjectsItemReader.Builder.create().apply(initializer).build()
