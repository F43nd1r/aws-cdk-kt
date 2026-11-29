package com.faendir.awscdkkt.generated.services.appfabric

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.appfabric.CfnAppBundle
import software.amazon.awscdk.services.appfabric.CfnAppBundleProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAppBundle(id: String, initializer: @AwsCdkDsl CfnAppBundle.() -> Unit = {}): CfnAppBundle = CfnAppBundle(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAppBundle(
  id: String,
  props: CfnAppBundleProps,
  initializer: @AwsCdkDsl CfnAppBundle.() -> Unit = {},
): CfnAppBundle = CfnAppBundle(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAppBundle(id: String, initializer: @AwsCdkDsl CfnAppBundle.Builder.() -> Unit = {}): CfnAppBundle = CfnAppBundle.Builder.create(this, id).apply(initializer).build()
