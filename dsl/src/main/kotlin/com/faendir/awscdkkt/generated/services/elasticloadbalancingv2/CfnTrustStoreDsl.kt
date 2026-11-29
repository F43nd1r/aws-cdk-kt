package com.faendir.awscdkkt.generated.services.elasticloadbalancingv2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.elasticloadbalancingv2.CfnTrustStore
import software.amazon.awscdk.services.elasticloadbalancingv2.CfnTrustStoreProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTrustStore(id: String, initializer: @AwsCdkDsl CfnTrustStore.() -> Unit = {}): CfnTrustStore = CfnTrustStore(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTrustStore(
  id: String,
  props: CfnTrustStoreProps,
  initializer: @AwsCdkDsl CfnTrustStore.() -> Unit = {},
): CfnTrustStore = CfnTrustStore(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTrustStore(id: String, initializer: @AwsCdkDsl CfnTrustStore.Builder.() -> Unit = {}): CfnTrustStore = CfnTrustStore.Builder.create(this, id).apply(initializer).build()
