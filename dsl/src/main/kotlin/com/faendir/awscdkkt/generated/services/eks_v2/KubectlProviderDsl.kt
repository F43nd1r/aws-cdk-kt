package com.faendir.awscdkkt.generated.services.eks_v2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.eks_v2.KubectlProvider
import software.amazon.awscdk.services.eks_v2.KubectlProviderProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.kubectlProvider(
  id: String,
  props: KubectlProviderProps,
  initializer: @AwsCdkDsl KubectlProvider.() -> Unit = {},
): KubectlProvider = KubectlProvider(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildKubectlProvider(id: String, initializer: @AwsCdkDsl KubectlProvider.Builder.() -> Unit = {}): KubectlProvider = KubectlProvider.Builder.create(this, id).apply(initializer).build()
