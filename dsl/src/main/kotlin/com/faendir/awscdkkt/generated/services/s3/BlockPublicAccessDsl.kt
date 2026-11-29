package com.faendir.awscdkkt.generated.services.s3

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.s3.BlockPublicAccess

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildBlockPublicAccess(initializer: @AwsCdkDsl BlockPublicAccess.Builder.() -> Unit = {}): BlockPublicAccess = BlockPublicAccess.Builder.create().apply(initializer).build()
