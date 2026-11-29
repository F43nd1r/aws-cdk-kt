package com.faendir.awscdkkt.generated.services.iam

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.iam.PolicyStatement

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildPolicyStatement(initializer: @AwsCdkDsl PolicyStatement.Builder.() -> Unit = {}): PolicyStatement = PolicyStatement.Builder.create().apply(initializer).build()
