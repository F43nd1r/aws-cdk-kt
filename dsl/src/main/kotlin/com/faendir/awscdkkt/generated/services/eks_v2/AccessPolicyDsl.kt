package com.faendir.awscdkkt.generated.services.eks_v2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.eks_v2.AccessPolicy

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildAccessPolicy(initializer: @AwsCdkDsl AccessPolicy.Builder.() -> Unit = {}): AccessPolicy = AccessPolicy.Builder.create().apply(initializer).build()
