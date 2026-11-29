package com.faendir.awscdkkt.generated.services.eks_v2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.eks_v2.ServiceAccount
import software.amazon.awscdk.services.eks_v2.ServiceAccountProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.serviceAccount(
  id: String,
  props: ServiceAccountProps,
  initializer: @AwsCdkDsl ServiceAccount.() -> Unit = {},
): ServiceAccount = ServiceAccount(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildServiceAccount(id: String, initializer: @AwsCdkDsl ServiceAccount.Builder.() -> Unit = {}): ServiceAccount = ServiceAccount.Builder.create(this, id).apply(initializer).build()
