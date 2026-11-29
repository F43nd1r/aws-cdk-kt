package com.faendir.awscdkkt.generated.interfaces.iam

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.iam.PolicyReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildPolicyReference(initializer: @AwsCdkDsl PolicyReference.Builder.() -> Unit = {}): PolicyReference = PolicyReference.Builder().apply(initializer).build()
