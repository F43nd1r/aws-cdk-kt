package com.faendir.awscdkkt.generated.services.securityhub

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.securityhub.CfnHub
import software.amazon.awscdk.services.securityhub.CfnHubProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnHub(id: String, initializer: @AwsCdkDsl CfnHub.() -> Unit = {}): CfnHub = CfnHub(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnHub(
  id: String,
  props: CfnHubProps,
  initializer: @AwsCdkDsl CfnHub.() -> Unit = {},
): CfnHub = CfnHub(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnHub(id: String, initializer: @AwsCdkDsl CfnHub.Builder.() -> Unit = {}): CfnHub = CfnHub.Builder.create(this, id).apply(initializer).build()
