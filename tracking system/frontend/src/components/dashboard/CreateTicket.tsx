'use client'

import { useState } from 'react'
import { useForm } from 'react-hook-form'
import { useRouter } from 'next/navigation'
import { toast } from 'react-hot-toast'
import { Plus, Loader2 } from 'lucide-react'

interface CreateTicketData {
  subject: string
  description: string
  priority: 'LOW' | 'MEDIUM' | 'HIGH' | 'URGENT'
}

export default function CreateTicket() {
  const [isLoading, setIsLoading] = useState(false)
  const router = useRouter()
  
  const {
    register,
    handleSubmit,
    reset,
    formState: { errors },
  } = useForm<CreateTicketData>()

  const onSubmit = async (data: CreateTicketData) => {
    setIsLoading(true)
    
    try {
      const response = await fetch('/api/tickets', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(data),
      })

      if (response.ok) {
        toast.success('Ticket created successfully!')
        reset()
        router.push('/dashboard')
      } else {
        const error = await response.text()
        toast.error(error || 'Failed to create ticket')
      }
    } catch (error) {
      toast.error('An error occurred while creating the ticket')
      console.error('Create ticket error:', error)
    } finally {
      setIsLoading(false)
    }
  }

  return (
    <div className="max-w-2xl mx-auto">
      <div className="mb-6">
        <h2 className="text-2xl font-bold text-gray-900">Create New Ticket</h2>
        <p className="text-gray-600 mt-1">
          Submit a new support ticket for assistance
        </p>
      </div>

      <form onSubmit={handleSubmit(onSubmit)} className="card space-y-6">
        <div>
          <label htmlFor="subject" className="block text-sm font-medium text-gray-700 mb-1">
            Subject *
          </label>
          <input
            {...register('subject', { 
              required: 'Subject is required',
              maxLength: { value: 200, message: 'Subject must not exceed 200 characters' }
            })}
            type="text"
            id="subject"
            className="input"
            placeholder="Brief description of the issue"
          />
          {errors.subject && (
            <p className="text-sm text-red-600 mt-1">{errors.subject.message}</p>
          )}
        </div>

        <div>
          <label htmlFor="description" className="block text-sm font-medium text-gray-700 mb-1">
            Description *
          </label>
          <textarea
            {...register('description', { 
              required: 'Description is required',
              maxLength: { value: 2000, message: 'Description must not exceed 2000 characters' }
            })}
            id="description"
            rows={6}
            className="input resize-none"
            placeholder="Detailed description of the issue, steps to reproduce, and any relevant information"
          />
          {errors.description && (
            <p className="text-sm text-red-600 mt-1">{errors.description.message}</p>
          )}
        </div>

        <div>
          <label htmlFor="priority" className="block text-sm font-medium text-gray-700 mb-1">
            Priority *
          </label>
          <select
            {...register('priority', { required: 'Priority is required' })}
            id="priority"
            className="input"
          >
            <option value="">Select priority</option>
            <option value="LOW">Low</option>
            <option value="MEDIUM">Medium</option>
            <option value="HIGH">High</option>
            <option value="URGENT">Urgent</option>
          </select>
          {errors.priority && (
            <p className="text-sm text-red-600 mt-1">{errors.priority.message}</p>
          )}
        </div>

        <div className="flex space-x-4">
          <button
            type="submit"
            disabled={isLoading}
            className="btn-primary flex items-center"
          >
            {isLoading ? (
              <Loader2 className="w-4 h-4 animate-spin mr-2" />
            ) : (
              <Plus className="w-4 h-4 mr-2" />
            )}
            {isLoading ? 'Creating...' : 'Create Ticket'}
          </button>
          
          <button
            type="button"
            onClick={() => router.push('/dashboard')}
            className="btn-secondary"
          >
            Cancel
          </button>
        </div>
      </form>
    </div>
  )
} 