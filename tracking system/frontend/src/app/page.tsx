'use client'

import { useState, useEffect } from 'react'
import { useRouter } from 'next/navigation'
import LoginForm from '@/components/auth/LoginForm'
import Dashboard from '@/components/dashboard/Dashboard'
import { useAuthStore } from '@/stores/authStore'

export default function Home() {
  const { isAuthenticated, user } = useAuthStore()
  const router = useRouter()

  useEffect(() => {
    // Check if user is authenticated on component mount
    if (isAuthenticated && user) {
      router.push('/dashboard')
    }
  }, [isAuthenticated, user, router])

  if (isAuthenticated && user) {
    return <Dashboard />
  }

  return (
    <div className="min-h-screen bg-gradient-to-br from-primary-50 to-primary-100 flex items-center justify-center p-4">
      <div className="w-full max-w-md">
        <div className="text-center mb-8">
          <h1 className="text-4xl font-bold text-primary-900 mb-2">
            🎓 Ticketing System
          </h1>
          <p className="text-gray-600">
            Manage your support tickets efficiently
          </p>
        </div>
        
        <div className="card">
          <LoginForm />
        </div>
        
        <div className="text-center mt-6 text-sm text-gray-500">
          <p>Demo Credentials:</p>
          <div className="mt-2 space-y-1">
            <p><strong>Admin:</strong> admin@system.com / admin123</p>
            <p><strong>Agent:</strong> agent@system.com / agent123</p>
            <p><strong>User:</strong> user@system.com / user123</p>
          </div>
        </div>
      </div>
    </div>
  )
} 