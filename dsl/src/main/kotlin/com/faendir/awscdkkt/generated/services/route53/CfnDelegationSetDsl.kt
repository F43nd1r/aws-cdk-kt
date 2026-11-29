package com.faendir.awscdkkt.generated.services.route53

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53.CfnDelegationSet
import software.amazon.awscdk.services.route53.CfnDelegationSetProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDelegationSet(id: String, initializer: @AwsCdkDsl CfnDelegationSet.() -> Unit = {}): CfnDelegationSet = CfnDelegationSet(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDelegationSet(
  id: String,
  props: CfnDelegationSetProps,
  initializer: @AwsCdkDsl CfnDelegationSet.() -> Unit = {},
): CfnDelegationSet = CfnDelegationSet(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDelegationSet(id: String, initializer: @AwsCdkDsl CfnDelegationSet.Builder.() -> Unit = {}): CfnDelegationSet = CfnDelegationSet.Builder.create(this, id).apply(initializer).build()
