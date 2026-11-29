package com.faendir.awscdkkt.generated.services.appfabric

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.appfabric.CfnAppAuthorization
import software.amazon.awscdk.services.appfabric.CfnAppAuthorizationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAppAuthorization(
  id: String,
  props: CfnAppAuthorizationProps,
  initializer: @AwsCdkDsl CfnAppAuthorization.() -> Unit = {},
): CfnAppAuthorization = CfnAppAuthorization(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAppAuthorization(id: String, initializer: @AwsCdkDsl CfnAppAuthorization.Builder.() -> Unit = {}): CfnAppAuthorization = CfnAppAuthorization.Builder.create(this, id).apply(initializer).build()
