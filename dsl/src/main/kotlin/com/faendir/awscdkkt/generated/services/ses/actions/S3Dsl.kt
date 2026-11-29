package com.faendir.awscdkkt.generated.services.ses.actions

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.ses.actions.S3

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildS3(initializer: @AwsCdkDsl S3.Builder.() -> Unit = {}): S3 = S3.Builder.create().apply(initializer).build()
