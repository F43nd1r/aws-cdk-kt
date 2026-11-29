package com.faendir.awscdkkt.generated.services.cloudtrail

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.cloudtrail.S3EventSelector

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildS3EventSelector(initializer: @AwsCdkDsl S3EventSelector.Builder.() -> Unit = {}): S3EventSelector = S3EventSelector.Builder().apply(initializer).build()
